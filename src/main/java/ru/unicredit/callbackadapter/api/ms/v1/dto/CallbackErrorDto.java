package ru.unicredit.callbackadapter.api.ms.v1.dto;

import java.time.OffsetDateTime;
import java.util.UUID;

public record CallbackErrorDto(
        UUID operationId,
        UUID correlationId,
        String callbackType,
        String code,
        String pcrCode,
        String message,
        String albumVersion,
        String limitInformation,
        String operationInformationKv,
        OffsetDateTime messageCreationDateTime,
        String additionalParameters
) {
}
