package ru.unicredit.callbackadapter.api.callback.v4.mapper;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.json.JsonMapper;
import org.springframework.stereotype.Component;
import ru.unicredit.callbackadapter.api.callback.v4.dto.OrganisationWalletResponse;
import ru.unicredit.callbackadapter.entity.CallbackResponse;
import ru.unicredit.callbackadapter.entity.OrganisationRegistration;

@Component
public class OrganisationRegistrationMapper {

    private final JsonMapper jsonMapper;

    public OrganisationRegistrationMapper(JsonMapper jsonMapper) {
        this.jsonMapper = jsonMapper;
    }

    public OrganisationRegistration toEntity(OrganisationWalletResponse payload, CallbackResponse callbackResponse) {
        return OrganisationRegistration.builder()
                .callbackResponse(callbackResponse)
                .operationId(payload.operationId())
                .correlationId(payload.correlationId())
                .participantId(payload.participantId())
                .participantWalletId(payload.participantWalletId())
                .organisationId(payload.organisationId())
                .albumVersion(payload.albumVersion().value())
                .organisationStatus(payload.organisationStatus().value())
                .walletStatus(payload.walletStatus().value())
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
