package ru.unicredit.callbackadapter.api.ms.v1.mapper;

import org.springframework.stereotype.Component;
import ru.unicredit.callbackadapter.api.ms.v1.dto.OrganisationSellingDCDto;
import ru.unicredit.callbackadapter.entity.OrganisationSellingDC;

@Component
public class OrganisationSellingDCDtoMapper {

    public OrganisationSellingDCDto toDto(OrganisationSellingDC organisationSellingDC) {
        return new OrganisationSellingDCDto(
                organisationSellingDC.getMessageId(),
                organisationSellingDC.getMessageCreationDateTime(),
                organisationSellingDC.getFromParticipantId(),
                organisationSellingDC.getToParticipantId(),
                organisationSellingDC.getOperationId(),
                organisationSellingDC.getTotalAmount(),
                organisationSellingDC.getTotalAmountCurrency(),
                organisationSellingDC.getSettlementDateTime(),
                organisationSellingDC.getSellerWalletId(),
                organisationSellingDC.getSellerBankAccountNumber(),
                organisationSellingDC.getSellerBankAccountScheme()
        );
    }
}
