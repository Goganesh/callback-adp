package ru.unicredit.callbackadapter.service;

import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ru.unicredit.callbackadapter.api.ms.v1.dto.CallbackErrorDto;
import ru.unicredit.callbackadapter.api.ms.v1.dto.CallbackResultDto;
import ru.unicredit.callbackadapter.api.ms.v1.mapper.CallbackErrorDtoMapper;
import ru.unicredit.callbackadapter.api.ms.v1.mapper.OrganisationBuyingDCDtoMapper;
import ru.unicredit.callbackadapter.api.ms.v1.mapper.OrganisationCertRegistrationDtoMapper;
import ru.unicredit.callbackadapter.api.ms.v1.mapper.OrganisationRegistrationDtoMapper;
import ru.unicredit.callbackadapter.api.ms.v1.mapper.OrganisationSellingDCPossibilityResponseDtoMapper;
import ru.unicredit.callbackadapter.api.ms.v1.mapper.OrganisationSellingDCDtoMapper;
import ru.unicredit.callbackadapter.entity.CallbackResponse;
import ru.unicredit.callbackadapter.entity.CallbackStatus;
import ru.unicredit.callbackadapter.entity.CallbackType;
import ru.unicredit.callbackadapter.repository.CallbackResponseRepository;

@Service
public class OrganisationCallbackResultService {

    private final CallbackResponseRepository callbackResponseRepository;
    private final CallbackErrorService callbackErrorService;
    private final OrganisationRegistrationService organisationRegistrationService;
    private final OrganisationCertRegistrationService organisationCertRegistrationService;
    private final OrganisationBuyingDCService organisationBuyingDCService;
    private final OrganisationSellingDCService organisationSellingDCService;
    private final OrganisationSellingDCPossibilityResponseService possibilityResponseService;
    private final CallbackErrorDtoMapper callbackErrorDtoMapper;
    private final OrganisationRegistrationDtoMapper organisationRegistrationDtoMapper;
    private final OrganisationCertRegistrationDtoMapper organisationCertRegistrationDtoMapper;
    private final OrganisationBuyingDCDtoMapper organisationBuyingDCDtoMapper;
    private final OrganisationSellingDCDtoMapper organisationSellingDCDtoMapper;
    private final OrganisationSellingDCPossibilityResponseDtoMapper possibilityResponseDtoMapper;

    public OrganisationCallbackResultService(
            CallbackResponseRepository callbackResponseRepository,
            CallbackErrorService callbackErrorService,
            OrganisationRegistrationService organisationRegistrationService,
            OrganisationCertRegistrationService organisationCertRegistrationService,
            OrganisationBuyingDCService organisationBuyingDCService,
            OrganisationSellingDCService organisationSellingDCService,
            OrganisationSellingDCPossibilityResponseService possibilityResponseService,
            CallbackErrorDtoMapper callbackErrorDtoMapper,
            OrganisationRegistrationDtoMapper organisationRegistrationDtoMapper,
            OrganisationCertRegistrationDtoMapper organisationCertRegistrationDtoMapper,
            OrganisationBuyingDCDtoMapper organisationBuyingDCDtoMapper,
            OrganisationSellingDCDtoMapper organisationSellingDCDtoMapper,
            OrganisationSellingDCPossibilityResponseDtoMapper possibilityResponseDtoMapper) {
        this.callbackResponseRepository = callbackResponseRepository;
        this.callbackErrorService = callbackErrorService;
        this.organisationRegistrationService = organisationRegistrationService;
        this.organisationCertRegistrationService = organisationCertRegistrationService;
        this.organisationBuyingDCService = organisationBuyingDCService;
        this.organisationSellingDCService = organisationSellingDCService;
        this.possibilityResponseService = possibilityResponseService;
        this.callbackErrorDtoMapper = callbackErrorDtoMapper;
        this.organisationRegistrationDtoMapper = organisationRegistrationDtoMapper;
        this.organisationCertRegistrationDtoMapper = organisationCertRegistrationDtoMapper;
        this.organisationBuyingDCDtoMapper = organisationBuyingDCDtoMapper;
        this.organisationSellingDCDtoMapper = organisationSellingDCDtoMapper;
        this.possibilityResponseDtoMapper = possibilityResponseDtoMapper;
    }

    @Transactional(readOnly = true)
    public CallbackResultDto<?> getResult(CallbackType callbackType, UUID correlationId) {
        CallbackResponse callbackResponse = callbackResponseRepository
                .findByCallbackTypeAndCorrelationId(callbackType, correlationId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        if (callbackResponse.getStatus() == CallbackStatus.ERROR) {
            CallbackErrorDto error = callbackErrorService.findByCallbackResponseId(callbackResponse.getId())
                    .map(callbackErrorDtoMapper::toDto)
                    .orElseThrow(() -> new IllegalStateException("Callback error payload is missing"));
            return toResult(callbackResponse, null, error);
        }

        Object data = switch (callbackType) {
            case OrganisationRegistration -> organisationRegistrationService.findByCallbackResponseId(callbackResponse.getId())
                    .map(organisationRegistrationDtoMapper::toDto)
                    .orElseThrow(() -> new IllegalStateException("Organisation registration payload is missing"));
            case OrganisationCertRegistration -> organisationCertRegistrationService.findByCallbackResponseId(callbackResponse.getId())
                    .map(organisationCertRegistrationDtoMapper::toDto)
                    .orElseThrow(() -> new IllegalStateException("Organisation cert registration payload is missing"));
            case OrganisationBuyingDC -> organisationBuyingDCService.findByCallbackResponseId(callbackResponse.getId())
                    .map(organisationBuyingDCDtoMapper::toDto)
                    .orElseThrow(() -> new IllegalStateException("Organisation buying DC payload is missing"));
            case OrganisationSellingDC -> organisationSellingDCService.findByCallbackResponseId(callbackResponse.getId())
                    .map(organisationSellingDCDtoMapper::toDto)
                    .orElseThrow(() -> new IllegalStateException("Organisation selling DC payload is missing"));
            case OrganisationSellingDCPossibilityResponse ->
                    possibilityResponseService.findByCallbackResponseId(callbackResponse.getId())
                            .map(possibilityResponseDtoMapper::toDto)
                            .orElseThrow(() -> new IllegalStateException(
                                    "Organisation selling DC possibility response payload is missing"));
        };

        return toResult(callbackResponse, data, null);
    }

    private CallbackResultDto<?> toResult(CallbackResponse callbackResponse, Object data, CallbackErrorDto error) {
        return new CallbackResultDto<>(
                callbackResponse.getId(),
                callbackResponse.getCreatedAt(),
                callbackResponse.getUpdatedAt(),
                callbackResponse.getCallbackType(),
                callbackResponse.getCorrelationId(),
                callbackResponse.getStatus(),
                data,
                error
        );
    }
}
