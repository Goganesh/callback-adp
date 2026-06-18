package ru.unicredit.callbackadapter.api.ms.v1.dto;

import java.time.OffsetDateTime;
import java.util.UUID;

public record OrganisationSellingDCPossibilityResponseDto(
        UUID messageId,
        OffsetDateTime messageCreationDateTime,
        String fromParticipantId,
        String toParticipantId,
        UUID operationId,
        byte[] model,
        UUID relatedMessageId,
        OffsetDateTime relatedMessageCreationDateTime,
        String relatedFromParticipantId,
        String relatedToParticipantId,
        UUID relatedOperationId
) {
}
