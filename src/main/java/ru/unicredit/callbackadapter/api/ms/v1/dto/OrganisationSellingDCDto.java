package ru.unicredit.callbackadapter.api.ms.v1.dto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

public record OrganisationSellingDCDto(
        UUID messageId,
        OffsetDateTime messageCreationDateTime,
        String fromParticipantId,
        String toParticipantId,
        UUID operationId,
        BigDecimal totalAmount,
        String totalAmountCurrency,
        OffsetDateTime settlementDateTime,
        String sellerWalletId,
        String sellerBankAccountNumber,
        String sellerBankAccountScheme
) {
}
