package ru.unicredit.callbackadapter.api.ms.v1.mapper;

import org.springframework.stereotype.Component;
import ru.unicredit.callbackadapter.api.ms.v1.dto.OrganisationBuyingDCDto;
import ru.unicredit.callbackadapter.entity.OrganisationBuyingDC;

@Component
public class OrganisationBuyingDCDtoMapper {

    public OrganisationBuyingDCDto toDto(OrganisationBuyingDC organisationBuyingDC) {
        return new OrganisationBuyingDCDto(
                organisationBuyingDC.getMessageId(),
                organisationBuyingDC.getMessageCreationDateTime(),
                organisationBuyingDC.getFromParticipantId(),
                organisationBuyingDC.getToParticipantId(),
                organisationBuyingDC.getOperationId(),
                organisationBuyingDC.getTotalAmount(),
                organisationBuyingDC.getTotalAmountCurrency(),
                organisationBuyingDC.getSettlementDateTime(),
                organisationBuyingDC.getBuyerOrganisationId(),
                organisationBuyingDC.getBuyerWalletId(),
                organisationBuyingDC.getBuyerDcAccountNumber(),
                organisationBuyingDC.getSellerFinancialIntermediaryId(),
                organisationBuyingDC.getSellerWalletId(),
                organisationBuyingDC.getSellerDcAccountNumber(),
                organisationBuyingDC.getIntermediaryId(),
                organisationBuyingDC.getBuyerBankAccountNumber(),
                organisationBuyingDC.getBuyerBankAccountScheme(),
                organisationBuyingDC.getBuyerBankClearingSystem(),
                organisationBuyingDC.getBuyerBankMemberId(),
                organisationBuyingDC.getDlDigestRecord(),
                organisationBuyingDC.getDlDigestSignature()
        );
    }
}
