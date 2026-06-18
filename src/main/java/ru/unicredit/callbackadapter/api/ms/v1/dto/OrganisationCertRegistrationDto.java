package ru.unicredit.callbackadapter.api.ms.v1.dto;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

public record OrganisationCertRegistrationDto(
        UUID operationId,
        UUID correlationId,
        String participantId,
        String participantWalletId,
        String organisationId,
        String albumVersion,
        String organisationStatus,
        String walletStatus,
        String agreementNumber,
        LocalDate agreementDate,
        String dcAccountNumber,
        String additionalInfo,
        OffsetDateTime messageCreationDateTime,
        String additionalParameters
) {
}
