package ru.unicredit.callbackadapter.service.document;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.json.JsonMapper;
import java.util.Base64;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ru.unicredit.callbackadapter.api.callback.v4.dto.OrganisationDocumentResponse;
import ru.unicredit.callbackadapter.entity.CallbackResponse;
import ru.unicredit.callbackadapter.entity.CallbackStatus;
import ru.unicredit.callbackadapter.entity.CallbackType;
import ru.unicredit.callbackadapter.repository.CallbackResponseRepository;
import ru.unicredit.callbackadapter.service.CbdcMessageValidationService;

@Service
public class OrganisationDocumentCallbackService {

    private final CallbackResponseRepository callbackResponseRepository;
    private final CbdcMessageValidationService cbdcMessageValidationService;
    private final Map<CallbackType, OrganisationDocumentCallbackHandler> handlers;
    private final JsonMapper jsonMapper;

    public OrganisationDocumentCallbackService(
            CallbackResponseRepository callbackResponseRepository,
            CbdcMessageValidationService cbdcMessageValidationService,
            List<OrganisationDocumentCallbackHandler> handlers,
            JsonMapper jsonMapper) {
        this.callbackResponseRepository = callbackResponseRepository;
        this.cbdcMessageValidationService = cbdcMessageValidationService;
        this.handlers = toHandlerMap(handlers);
        this.jsonMapper = jsonMapper;
    }

    @Transactional
    public void saveOrganisationDocument(
            CallbackType callbackType,
            String referenceId,
            OrganisationDocumentResponse payload) {
        String albumVersion = payload.albumVersion().value();

        CallbackResponse callbackResponse = callbackResponseRepository.save(CallbackResponse.builder()
                .callbackType(callbackType)
                .referenceId(referenceId)
                .correlationId(payload.correlationId())
                .status(CallbackStatus.SUCCESS)
                .albumVersion(albumVersion)
                .payload(toJson(payload))
                .build());

        byte[] xml = decodeBase64(payload.decryptedCbdcMessage());
        cbdcMessageValidationService.validateDecodedXml(callbackType, albumVersion, xml);

        handler(callbackType).handle(xml, callbackResponse);
    }

    private Map<CallbackType, OrganisationDocumentCallbackHandler> toHandlerMap(
            List<OrganisationDocumentCallbackHandler> handlers) {
        Map<CallbackType, OrganisationDocumentCallbackHandler> result = new EnumMap<>(CallbackType.class);
        for (OrganisationDocumentCallbackHandler handler : handlers) {
            OrganisationDocumentCallbackHandler previous = result.put(handler.callbackType(), handler);
            if (previous != null) {
                throw new IllegalStateException(
                        "Duplicate organisation document callback handler for callbackType " + handler.callbackType());
            }
        }
        return result;
    }

    private OrganisationDocumentCallbackHandler handler(CallbackType callbackType) {
        OrganisationDocumentCallbackHandler handler = handlers.get(callbackType);
        if (handler == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "callbackType " + callbackType + " is not supported for organisation document callback");
        }
        return handler;
    }

    private byte[] decodeBase64(String value) {
        if (value == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "decryptedCbdcMessage is required");
        }
        try {
            return Base64.getDecoder().decode(value);
        } catch (IllegalArgumentException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "decryptedCbdcMessage is not valid Base64", ex);
        }
    }

    private String toJson(Object payload) {
        if (payload == null) {
            return null;
        }
        try {
            return jsonMapper.writeValueAsString(payload);
        } catch (JsonProcessingException ex) {
            throw new IllegalStateException("Failed to serialize callback payload", ex);
        }
    }
}
