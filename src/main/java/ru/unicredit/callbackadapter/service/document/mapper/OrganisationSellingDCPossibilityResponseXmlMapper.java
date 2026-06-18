package ru.unicredit.callbackadapter.service.document.mapper;

import org.springframework.stereotype.Component;
import ru.unicredit.callbackadapter.entity.CallbackResponse;
import ru.unicredit.callbackadapter.entity.OrganisationSellingDCPossibilityResponse;
import ru.unicredit.callbackadapter.xml.cbdc.v202403.organisationsellingdcpossibilityresponse.CBDCMessageHeader21;
import ru.unicredit.callbackadapter.xml.cbdc.v202403.organisationsellingdcpossibilityresponse.DCTransactionPossibilityResponse;
import ru.unicredit.callbackadapter.xml.cbdc.v202403.organisationsellingdcpossibilityresponse.Document;

@Component
public class OrganisationSellingDCPossibilityResponseXmlMapper extends CbdcXmlMapperSupport {

    public OrganisationSellingDCPossibilityResponseXmlMapper() {
        super(Document.class);
    }

    public OrganisationSellingDCPossibilityResponse toEntity(byte[] xml, CallbackResponse callbackResponse) {
        Document document = unmarshal(xml, Document.class);
        DCTransactionPossibilityResponse possibilityResponse = document.getDCTxPssbltyRspn();
        CBDCMessageHeader21 messageHeader = possibilityResponse.getMsgHdr();
        CBDCMessageHeader21 relatedMessageHeader = possibilityResponse.getRltdMsgHdr();

        return OrganisationSellingDCPossibilityResponse.builder()
                .callbackResponse(callbackResponse)
                .messageId(uuid(messageHeader.getMsgId()))
                .messageCreationDateTime(offsetDateTime(messageHeader.getCreDt()))
                .fromParticipantId(messageHeader.getFr())
                .toParticipantId(messageHeader.getTo())
                .operationId(uuid(messageHeader.getOprId()))
                .model(possibilityResponse.getMdl())
                .relatedMessageId(uuid(relatedMessageHeader.getMsgId()))
                .relatedMessageCreationDateTime(offsetDateTime(relatedMessageHeader.getCreDt()))
                .relatedFromParticipantId(relatedMessageHeader.getFr())
                .relatedToParticipantId(relatedMessageHeader.getTo())
                .relatedOperationId(uuid(relatedMessageHeader.getOprId()))
                .build();
    }
}
