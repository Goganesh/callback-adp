package ru.unicredit.callbackadapter.service.document.mapper;

import org.springframework.stereotype.Component;
import ru.unicredit.callbackadapter.entity.CallbackResponse;
import ru.unicredit.callbackadapter.entity.OrganisationSellingDC;
import ru.unicredit.callbackadapter.xml.cbdc.v202403.organisationsellingnotification.CBDCBankTransferResidentInformation1;
import ru.unicredit.callbackadapter.xml.cbdc.v202403.organisationsellingnotification.CBDCExchangeOperation34;
import ru.unicredit.callbackadapter.xml.cbdc.v202403.organisationsellingnotification.CBDCMessageHeader21;
import ru.unicredit.callbackadapter.xml.cbdc.v202403.organisationsellingnotification.CBDCWallet41;
import ru.unicredit.callbackadapter.xml.cbdc.v202403.organisationsellingnotification.Document;
import ru.unicredit.callbackadapter.xml.cbdc.v202403.organisationsellingnotification.GenericAccountIdentification11;
import ru.unicredit.callbackadapter.xml.cbdc.v202403.organisationsellingnotification.Notification;

@Component
public class OrganisationSellingDCXmlMapper extends CbdcXmlMapperSupport {

    public OrganisationSellingDCXmlMapper() {
        super(Document.class);
    }

    public OrganisationSellingDC toEntity(byte[] xml, CallbackResponse callbackResponse) {
        Document document = unmarshal(xml, Document.class);
        Notification notification = document.getNtfctn();
        CBDCMessageHeader21 messageHeader = notification.getMsgHdr();
        CBDCExchangeOperation34 exchangeOperation =
                notification.getOprInfAndSts().getOprInf().getDCXchgOprInf();
        CBDCWallet41 sellerWallet = exchangeOperation.getDgtlCcyTrfData().getDCSellr().getWllt();
        CBDCBankTransferResidentInformation1 sellerNationalId =
                exchangeOperation.getBkTrfDataXtnded().getSellrInf().getNtlId();
        GenericAccountIdentification11 sellerAccount = sellerNationalId.getAcct();

        return OrganisationSellingDC.builder()
                .callbackResponse(callbackResponse)
                .messageId(uuid(messageHeader.getMsgId()))
                .messageCreationDateTime(offsetDateTime(messageHeader.getCreDt()))
                .fromParticipantId(messageHeader.getFr())
                .toParticipantId(messageHeader.getTo())
                .operationId(uuid(messageHeader.getOprId()))
                .totalAmount(exchangeOperation.getXchgOprAmt().getTtlAmt().getValue())
                .totalAmountCurrency(exchangeOperation.getXchgOprAmt().getTtlAmt().getCcy())
                .settlementDateTime(offsetDateTime(exchangeOperation.getSttlmDtTm()))
                .sellerWalletId(sellerWallet.getId())
                .sellerBankAccountNumber(sellerAccount.getId())
                .sellerBankAccountScheme(sellerAccount.getSchmeNm().getPrtry().value())
                .build();
    }
}
