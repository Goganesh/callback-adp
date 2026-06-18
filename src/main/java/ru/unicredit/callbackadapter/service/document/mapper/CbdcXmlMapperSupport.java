package ru.unicredit.callbackadapter.service.document.mapper;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;
import java.io.ByteArrayInputStream;
import java.time.OffsetDateTime;
import java.util.UUID;
import javax.xml.XMLConstants;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import javax.xml.transform.sax.SAXSource;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;

abstract class CbdcXmlMapperSupport {

    private final JAXBContext jaxbContext;

    protected CbdcXmlMapperSupport(Class<?> contextType) {
        try {
            this.jaxbContext = JAXBContext.newInstance(contextType);
        } catch (JAXBException ex) {
            throw new IllegalStateException("Failed to initialize CBDC JAXB context", ex);
        }
    }

    protected final <T> T unmarshal(byte[] xml, Class<T> documentType) {
        try {
            Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
            JAXBElement<T> root = unmarshaller.unmarshal(toSecureSaxSource(xml), documentType);
            return root.getValue();
        } catch (JAXBException | ParserConfigurationException | SAXException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "decryptedCbdcMessage XML is invalid", ex);
        }
    }

    protected final OffsetDateTime offsetDateTime(XMLGregorianCalendar value) {
        return value.toGregorianCalendar().toZonedDateTime().toOffsetDateTime();
    }

    protected final UUID uuid(String value) {
        try {
            return UUID.fromString(value);
        } catch (IllegalArgumentException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "decryptedCbdcMessage XML contains invalid UUID", ex);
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
}
