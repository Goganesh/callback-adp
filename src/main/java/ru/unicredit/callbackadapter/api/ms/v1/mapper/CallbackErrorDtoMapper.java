package ru.unicredit.callbackadapter.api.ms.v1.mapper;

import org.springframework.stereotype.Component;
import ru.unicredit.callbackadapter.api.ms.v1.dto.CallbackErrorDto;
import ru.unicredit.callbackadapter.entity.CallbackError;

@Component
public class CallbackErrorDtoMapper {

    public CallbackErrorDto toDto(CallbackError callbackError) {
        return new CallbackErrorDto(
                callbackError.getOperationId(),
                callbackError.getCorrelationId(),
                callbackError.getCallbackType(),
                callbackError.getCode(),
                callbackError.getPcrCode(),
                callbackError.getMessage(),
                callbackError.getAlbumVersion(),
                callbackError.getLimitInformation(),
                callbackError.getOperationInformationKv(),
                callbackError.getMessageCreationDateTime(),
                callbackError.getAdditionalParameters()
        );
    }
}
