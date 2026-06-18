package ru.unicredit.callbackadapter.service.document.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.charset.StandardCharsets;
import java.time.OffsetDateTime;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import ru.unicredit.callbackadapter.entity.CallbackResponse;
import ru.unicredit.callbackadapter.entity.OrganisationBuyingDC;

class OrganisationBuyingDCXmlMapperTest {

    private final OrganisationBuyingDCXmlMapper mapper = new OrganisationBuyingDCXmlMapper();

    @Test
    void mapsOrganisationBuyingDcXmlToEntity() {
        CallbackResponse callbackResponse = CallbackResponse.builder().build();

        OrganisationBuyingDC result = mapper.toEntity(xml(), callbackResponse);

        assertThat(result.getCallbackResponse()).isSameAs(callbackResponse);
        assertThat(result.getMessageId()).isEqualTo(UUID.fromString("245080f4-c96b-4bec-b6c8-f3753a035681"));
        assertThat(result.getMessageCreationDateTime()).isEqualTo(OffsetDateTime.parse("2026-05-22T13:00:28Z"));
        assertThat(result.getFromParticipantId())
                .isEqualTo("g.ru.cbrdc.prt.depo.66666666-6666-4666-8666-666666666666");
        assertThat(result.getToParticipantId())
                .isEqualTo("g.ru.cbrdc.prt.org.57ac58cd-7308-4a07-bea3-986d9b6b93b1");
        assertThat(result.getOperationId()).isEqualTo(UUID.fromString("19234166-f028-422e-a020-7c6e0c74fafb"));
        assertThat(result.getTotalAmount()).isEqualByComparingTo("200.00");
        assertThat(result.getTotalAmountCurrency()).isEqualTo("RUB");
        assertThat(result.getSettlementDateTime()).isEqualTo(OffsetDateTime.parse("2026-05-22T13:00:28Z"));
        assertThat(result.getBuyerOrganisationId()).isNull();
        assertThat(result.getBuyerWalletId())
                .isEqualTo("g.ru.cbrdc.wlt.clt.8ab337c2-9986-4cd7-a0d9-e780bbfbe27e");
        assertThat(result.getBuyerDcAccountNumber()).isNull();
        assertThat(result.getSellerFinancialIntermediaryId()).isNull();
        assertThat(result.getSellerWalletId()).isNull();
        assertThat(result.getSellerDcAccountNumber()).isNull();
        assertThat(result.getIntermediaryId()).isNull();
        assertThat(result.getBuyerBankAccountNumber()).isEqualTo("40702810300014691743");
        assertThat(result.getBuyerBankAccountScheme()).isEqualTo("BBAN");
        assertThat(result.getBuyerBankClearingSystem()).isNull();
        assertThat(result.getBuyerBankMemberId()).isNull();
        assertThat(result.getDlDigestRecord()).isNull();
        assertThat(result.getDlDigestSignature()).isNull();
    }

    private byte[] xml() {
        return """
                <?xml version="1.0" encoding="UTF-8"?><Document xmlns="urn:iso:std:iso:20022:tech:xsd:cbdc.777.001.04.OrganisationDCBuyingNotification_2024.03"><Ntfctn><MsgHdr><MsgId>245080f4-c96b-4bec-b6c8-f3753a035681</MsgId><CreDt>2026-05-22T13:00:28Z</CreDt><Fr>g.ru.cbrdc.prt.depo.66666666-6666-4666-8666-666666666666</Fr><To>g.ru.cbrdc.prt.org.57ac58cd-7308-4a07-bea3-986d9b6b93b1</To><OprId>19234166-f028-422e-a020-7c6e0c74fafb</OprId></MsgHdr><OprInfAndSts><OprInf><DCXchgOprInf><XchgOprAmt><TtlAmt Ccy="RUB">200.00</TtlAmt></XchgOprAmt><DgtlCcyTrfData><DCBuyr><Wllt><Id>g.ru.cbrdc.wlt.clt.8ab337c2-9986-4cd7-a0d9-e780bbfbe27e</Id><Bal><TtlAmt Ccy="RUB">200.00</TtlAmt><TtlBlckdAmt Ccy="RUB">0.00</TtlBlckdAmt><CurBal Ccy="RUB">200.00</CurBal></Bal></Wllt></DCBuyr></DgtlCcyTrfData><BkTrfDataXtnded><BuyrInf><NtlId><Acct><Id>40702810300014691743</Id><SchmeNm><Prtry>BBAN</Prtry></SchmeNm></Acct></NtlId></BuyrInf></BkTrfDataXtnded><SttlmDtTm>2026-05-22T13:00:28Z</SttlmDtTm></DCXchgOprInf></OprInf></OprInfAndSts></Ntfctn></Document>
                """.getBytes(StandardCharsets.UTF_8);
    }
}
