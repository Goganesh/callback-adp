package ru.unicredit.callbackadapter.api.ms.v1.dto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

public record OrganisationBuyingDCDto(
        UUID messageId,
        OffsetDateTime messageCreationDateTime,
        String fromParticipantId,
        String toParticipantId,
        UUID operationId,
        BigDecimal totalAmount,
        String totalAmountCurrency,
        OffsetDateTime settlementDateTime,
        String buyerOrganisationId,
        String buyerWalletId,
        String buyerDcAccountNumber,
        String sellerFinancialIntermediaryId,
        String sellerWalletId,
        String sellerDcAccountNumber,
        String intermediaryId,
        String buyerBankAccountNumber,
        String buyerBankAccountScheme,
        String buyerBankClearingSystem,
        String buyerBankMemberId,
        String dlDigestRecord,
        String dlDigestSignature
) {
}
