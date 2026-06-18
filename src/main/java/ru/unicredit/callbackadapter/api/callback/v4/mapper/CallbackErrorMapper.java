package ru.unicredit.callbackadapter.api.callback.v4.mapper;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.json.JsonMapper;
import org.springframework.stereotype.Component;
import ru.unicredit.callbackadapter.api.callback.v4.dto.CallbackErrorResponse;
import ru.unicredit.callbackadapter.api.callback.v4.dto.album.ErrorAlbumVersion;
import ru.unicredit.callbackadapter.entity.CallbackError;
import ru.unicredit.callbackadapter.entity.CallbackResponse;

@Component
public class CallbackErrorMapper {

    private final JsonMapper jsonMapper;

    public CallbackErrorMapper(JsonMapper jsonMapper) {
        this.jsonMapper = jsonMapper;
    }

    public CallbackError toEntity(CallbackErrorResponse payload, CallbackResponse callbackResponse) {
        return CallbackError.builder()
                .callbackResponse(callbackResponse)
                .operationId(payload.operationId())
                .correlationId(payload.correlationId())
                .callbackType(payload.callbackType().name())
                .code(payload.code())
                .pcrCode(payload.pcrCode())
                .message(payload.message())
                .albumVersion(toValue(payload.albumVersion()))
                .limitInformation(payload.limitInformation())
                .operationInformationKv(toJson(payload.operationInformationKv()))
                .messageCreationDateTime(payload.messageCreationDateTime())
                .additionalParameters(toJson(payload.additionalParameters()))
                .build();
    }

    private String toValue(ErrorAlbumVersion albumVersion) {
        return albumVersion == null ? null : albumVersion.value();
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
