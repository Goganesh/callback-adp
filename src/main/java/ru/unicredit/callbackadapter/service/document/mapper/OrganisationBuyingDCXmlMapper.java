package ru.unicredit.callbackadapter.service.document.mapper;

import org.springframework.stereotype.Component;
import ru.unicredit.callbackadapter.entity.CallbackResponse;
import ru.unicredit.callbackadapter.entity.OrganisationBuyingDC;
import ru.unicredit.callbackadapter.xml.cbdc.v202403.organisationbuyingnotification.CBDCBankTransferResidentInformation1;
import ru.unicredit.callbackadapter.xml.cbdc.v202403.organisationbuyingnotification.CBDCExchangeOperation32;
import ru.unicredit.callbackadapter.xml.cbdc.v202403.organisationbuyingnotification.CBDCMessageHeader21;
import ru.unicredit.callbackadapter.xml.cbdc.v202403.organisationbuyingnotification.CBDCWallet41;
import ru.unicredit.callbackadapter.xml.cbdc.v202403.organisationbuyingnotification.Document;
import ru.unicredit.callbackadapter.xml.cbdc.v202403.organisationbuyingnotification.GenericAccountIdentification11;
import ru.unicredit.callbackadapter.xml.cbdc.v202403.organisationbuyingnotification.Notification;

@Component
public class OrganisationBuyingDCXmlMapper extends CbdcXmlMapperSupport {

    public OrganisationBuyingDCXmlMapper() {
        super(Document.class);
    }

    public OrganisationBuyingDC toEntity(byte[] xml, CallbackResponse callbackResponse) {
        Document document = unmarshal(xml, Document.class);
        Notification notification = document.getNtfctn();
        CBDCMessageHeader21 messageHeader = notification.getMsgHdr();
        CBDCExchangeOperation32 exchangeOperation =
                notification.getOprInfAndSts().getOprInf().getDCXchgOprInf();
        CBDCWallet41 buyerWallet = exchangeOperation.getDgtlCcyTrfData().getDCBuyr().getWllt();
        CBDCBankTransferResidentInformation1 buyerNationalId =
                exchangeOperation.getBkTrfDataXtnded().getBuyrInf().getNtlId();
        GenericAccountIdentification11 buyerAccount = buyerNationalId.getAcct();

        return OrganisationBuyingDC.builder()
                .callbackResponse(callbackResponse)
                .messageId(uuid(messageHeader.getMsgId()))
                .messageCreationDateTime(offsetDateTime(messageHeader.getCreDt()))
                .fromParticipantId(messageHeader.getFr())
                .toParticipantId(messageHeader.getTo())
                .operationId(uuid(messageHeader.getOprId()))
                .totalAmount(exchangeOperation.getXchgOprAmt().getTtlAmt().getValue())
                .totalAmountCurrency(exchangeOperation.getXchgOprAmt().getTtlAmt().getCcy())
                .settlementDateTime(offsetDateTime(exchangeOperation.getSttlmDtTm()))
                .buyerWalletId(buyerWallet.getId())
                .buyerBankAccountNumber(buyerAccount.getId())
                .buyerBankAccountScheme(buyerAccount.getSchmeNm().getPrtry().value())
                .build();
    }
}
