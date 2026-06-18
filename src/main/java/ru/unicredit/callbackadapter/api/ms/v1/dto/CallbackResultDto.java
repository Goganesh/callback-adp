package ru.unicredit.callbackadapter.api.ms.v1.dto;

import java.time.LocalDateTime;
import java.util.UUID;
import ru.unicredit.callbackadapter.entity.CallbackStatus;
import ru.unicredit.callbackadapter.entity.CallbackType;

public record CallbackResultDto<T>(
        UUID id,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        CallbackType callbackType,
        UUID correlationId,
        CallbackStatus status,
        T data,
        CallbackErrorDto error
) {
}
