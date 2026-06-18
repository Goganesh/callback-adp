package ru.unicredit.callbackadapter.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.json.JsonMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.unicredit.callbackadapter.api.callback.v4.dto.CallbackErrorResponse;
import ru.unicredit.callbackadapter.api.callback.v4.dto.OrganisationCertRegistrationResponse;
import ru.unicredit.callbackadapter.api.callback.v4.dto.OrganisationWalletResponse;
import ru.unicredit.callbackadapter.api.callback.v4.mapper.CallbackErrorMapper;
import ru.unicredit.callbackadapter.api.callback.v4.mapper.OrganisationCertRegistrationMapper;
import ru.unicredit.callbackadapter.api.callback.v4.mapper.OrganisationRegistrationMapper;
import ru.unicredit.callbackadapter.entity.CallbackError;
import ru.unicredit.callbackadapter.entity.CallbackResponse;
import ru.unicredit.callbackadapter.entity.CallbackStatus;
import ru.unicredit.callbackadapter.entity.CallbackType;
import ru.unicredit.callbackadapter.entity.OrganisationCertRegistration;
import ru.unicredit.callbackadapter.entity.OrganisationRegistration;
import ru.unicredit.callbackadapter.repository.CallbackResponseRepository;

@Service
public class CallbackResponseService {

    private final CallbackResponseRepository callbackResponseRepository;
    private final CallbackErrorService callbackErrorService;
    private final OrganisationRegistrationService organisationRegistrationService;
    private final OrganisationCertRegistrationService organisationCertRegistrationService;
    private final CallbackErrorMapper callbackErrorMapper;
    private final OrganisationRegistrationMapper organisationRegistrationMapper;
    private final OrganisationCertRegistrationMapper organisationCertRegistrationMapper;
    private final JsonMapper jsonMapper;

    public CallbackResponseService(
            CallbackResponseRepository callbackResponseRepository,
            CallbackErrorService callbackErrorService,
            OrganisationRegistrationService organisationRegistrationService,
            OrganisationCertRegistrationService organisationCertRegistrationService,
            CallbackErrorMapper callbackErrorMapper,
            OrganisationRegistrationMapper organisationRegistrationMapper,
            OrganisationCertRegistrationMapper organisationCertRegistrationMapper,
            JsonMapper jsonMapper) {
        this.callbackResponseRepository = callbackResponseRepository;
        this.callbackErrorService = callbackErrorService;
        this.organisationRegistrationService = organisationRegistrationService;
        this.organisationCertRegistrationService = organisationCertRegistrationService;
        this.callbackErrorMapper = callbackErrorMapper;
        this.organisationRegistrationMapper = organisationRegistrationMapper;
        this.organisationCertRegistrationMapper = organisationCertRegistrationMapper;
        this.jsonMapper = jsonMapper;
    }

    @Transactional
    public void saveRegistrationOrganisation(String referenceId, OrganisationWalletResponse payload) {
        CallbackResponse callbackResponse = callbackResponseRepository.save(CallbackResponse.builder()
                .callbackType(CallbackType.OrganisationRegistration)
                .referenceId(referenceId)
                .correlationId(payload.correlationId())
                .status(CallbackStatus.SUCCESS)
                .albumVersion(payload.albumVersion().value())
                .payload(toJson(payload))
                .build());

        OrganisationRegistration organisationRegistration = organisationRegistrationMapper.toEntity(payload, callbackResponse);
        organisationRegistrationService.create(organisationRegistration);
    }

    @Transactional
    public void saveOrganisationCertRegistration(
            String referenceId,
            OrganisationCertRegistrationResponse payload) {
        CallbackResponse callbackResponse = callbackResponseRepository.save(CallbackResponse.builder()
                .callbackType(CallbackType.OrganisationCertRegistration)
                .referenceId(referenceId)
                .correlationId(payload.correlationId())
                .status(CallbackStatus.SUCCESS)
                .albumVersion(payload.albumVersion().value())
                .payload(toJson(payload))
                .build());

        OrganisationCertRegistration organisationCertRegistration = organisationCertRegistrationMapper.toEntity(payload, callbackResponse);
        organisationCertRegistrationService.create(organisationCertRegistration);
    }

    @Transactional
    public void saveCallbackError(String referenceId, CallbackErrorResponse payload) {
        CallbackResponse callbackResponse = callbackResponseRepository.save(CallbackResponse.builder()
                .callbackType(payload.callbackType())
                .referenceId(referenceId)
                .correlationId(payload.correlationId())
                .status(CallbackStatus.ERROR)
                .albumVersion(payload.albumVersion() == null ? null : payload.albumVersion().value())
                .payload(toJson(payload))
                .build());

        CallbackError callbackError = callbackErrorMapper.toEntity(payload, callbackResponse);
        callbackErrorService.create(callbackError);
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
