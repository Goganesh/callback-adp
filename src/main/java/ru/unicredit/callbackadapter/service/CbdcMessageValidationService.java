package ru.unicredit.callbackadapter.service;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import javax.xml.XMLConstants;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import javax.xml.transform.sax.SAXSource;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import ru.unicredit.callbackadapter.config.CbdcMessageValidationProperties;
import ru.unicredit.callbackadapter.entity.CallbackType;

@Service
public class CbdcMessageValidationService {

    private final Map<CbdcSchemaKey, Schema> schemas;

    public CbdcMessageValidationService(CbdcMessageValidationProperties properties) {
        this.schemas = loadSchemas(properties);
    }

    public void validateDecodedXml(CallbackType callbackType, String albumVersion, byte[] xml) {
        Schema schema = schemas.get(new CbdcSchemaKey(callbackType, albumVersion));
        if (schema == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "XSD schema is not configured for callbackType "
                            + callbackType
                            + " and albumVersion "
                            + albumVersion);
        }

        rejectDoctype(xml);
        validateXml(schema, xml);
    }

    private Map<CbdcSchemaKey, Schema> loadSchemas(CbdcMessageValidationProperties properties) {
        Map<CbdcSchemaKey, Schema> result = new HashMap<>();
        for (CbdcMessageValidationProperties.SchemaMapping schemaMapping : properties.getSchemas()) {
            CbdcSchemaKey key = new CbdcSchemaKey(schemaMapping.getCallbackType(), schemaMapping.getAlbumVersion());
            if (result.containsKey(key)) {
                throw new IllegalStateException(
                        "Duplicate XSD schema configuration for callbackType "
                                + key.callbackType()
                                + " and albumVersion "
                                + key.albumVersion());
            }
            result.put(key, loadSchema(schemaMapping.getPath()));
        }
        return result;
    }

    private Schema loadSchema(String path) {
        SchemaFactory schemaFactory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
        secureSchemaFactory(schemaFactory);

        try {
            ClassPathResource resource = new ClassPathResource(path);
            try (InputStream inputStream = resource.getInputStream()) {
                return schemaFactory.newSchema(new StreamSource(inputStream));
            }
        } catch (IOException | SAXException ex) {
            throw new IllegalStateException("Failed to load XSD schema " + path, ex);
        }
    }

    private void secureSchemaFactory(SchemaFactory schemaFactory) {
        try {
            schemaFactory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
            schemaFactory.setProperty(XMLConstants.ACCESS_EXTERNAL_DTD, "");
            schemaFactory.setProperty(XMLConstants.ACCESS_EXTERNAL_SCHEMA, "");
        } catch (SAXException ex) {
            throw new IllegalStateException("Failed to configure secure XSD validation", ex);
        }
    }

    private void rejectDoctype(byte[] xml) {
        String xmlPrefix = new String(xml, 0, Math.min(xml.length, 1024), StandardCharsets.UTF_8);
        if (xmlPrefix.contains("<!DOCTYPE")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "cbdcMessage XML must not contain DOCTYPE");
        }
    }

    private void validateXml(Schema schema, byte[] xml) {
        try {
            Validator validator = schema.newValidator();
            validator.setProperty(XMLConstants.ACCESS_EXTERNAL_DTD, "");
            validator.setProperty(XMLConstants.ACCESS_EXTERNAL_SCHEMA, "");
            validator.validate(toSecureSaxSource(xml));
        } catch (SAXException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "cbdcMessage XML does not match XSD schema", ex);
        } catch (IOException | ParserConfigurationException ex) {
            throw new IllegalStateException("Failed to validate cbdcMessage XML", ex);
        }
    }

    private SAXSource toSecureSaxSource(byte[] xml)
            throws ParserConfigurationException, SAXException {
        SAXParserFactory parserFactory = SAXParserFactory.newInstance();
        parserFactory.setNamespaceAware(true);
        parserFactory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
        parserFactory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        parserFactory.setFeature("http://xml.org/sax/features/external-general-entities", false);
        parserFactory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
        parserFactory.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);

        XMLReader xmlReader = parserFactory.newSAXParser().getXMLReader();
        return new SAXSource(xmlReader, new InputSource(new ByteArrayInputStream(xml)));
    }

    private record CbdcSchemaKey(CallbackType callbackType, String albumVersion) {
    }
}
