package ru.unicredit.callbackadapter.api.callback.v4.mapper;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.json.JsonMapper;
import org.springframework.stereotype.Component;
import ru.unicredit.callbackadapter.api.callback.v4.dto.OrganisationCertRegistrationResponse;
import ru.unicredit.callbackadapter.entity.CallbackResponse;
import ru.unicredit.callbackadapter.entity.OrganisationCertRegistration;

@Component
public class OrganisationCertRegistrationMapper {
    private final JsonMapper jsonMapper;

    public OrganisationCertRegistrationMapper(JsonMapper jsonMapper) {
        this.jsonMapper = jsonMapper;
    }

    public OrganisationCertRegistration toEntity(OrganisationCertRegistrationResponse payload, CallbackResponse callbackResponse) {
        return OrganisationCertRegistration.builder()
                .callbackResponse(callbackResponse)
                .operationId(payload.operationId())
                .correlationId(payload.correlationId())
                .participantId(payload.participantId())
                .participantWalletId(payload.participantWalletId())
                .organisationId(payload.organisationId())
                .albumVersion(payload.albumVersion().value())
                .organisationStatus(payload.organisationStatus().value())
                .walletStatus(payload.walletStatus().value())
                .agreementNumber(payload.agreementData().agreementNumber())
                .agreementDate(payload.agreementData().agreementDate())
                .dcAccountNumber(payload.agreementData().dcAccountNumber())
                .additionalInfo(payload.additionalInfo())
                .messageCreationDateTime(payload.messageCreationDateTime())
                .additionalParameters(toJson(payload.additionalParameters()))
                .build();
    }

    private String toJson(Object payload) {
        if (payload == null) {
            return null;
        }
        try {
            return jsonMapper.writeValueAsString(payload);
        } catch (JsonProcessingException ex) {
            throw new IllegalStateException("Failed to serialize callback error payload field", ex);
        }
    }
}
