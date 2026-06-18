package ru.unicredit.callbackadapter.api.ms.v1.dto;

import java.time.OffsetDateTime;
import java.util.UUID;

public record OrganisationRegistrationDto(
        UUID operationId,
        UUID correlationId,
        String participantId,
        String participantWalletId,
        String organisationId,
        String albumVersion,
        String organisationStatus,
        String walletStatus,
        OffsetDateTime messageCreationDateTime,
        String additionalParameters
) {
}
