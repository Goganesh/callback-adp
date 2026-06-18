package ru.unicredit.callbackadapter.service.document.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.charset.StandardCharsets;
import java.time.OffsetDateTime;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import ru.unicredit.callbackadapter.entity.CallbackResponse;
import ru.unicredit.callbackadapter.entity.OrganisationSellingDC;

class OrganisationSellingDCXmlMapperTest {

    private final OrganisationSellingDCXmlMapper mapper = new OrganisationSellingDCXmlMapper();

    @Test
    void mapsOrganisationSellingDcXmlToEntity() {
        CallbackResponse callbackResponse = CallbackResponse.builder().build();

        OrganisationSellingDC result = mapper.toEntity(xml(), callbackResponse);

        assertThat(result.getCallbackResponse()).isSameAs(callbackResponse);
        assertThat(result.getMessageId()).isEqualTo(UUID.fromString("7e7e2487-0157-49c7-b9dd-ca2a6385fb28"));
        assertThat(result.getMessageCreationDateTime()).isEqualTo(OffsetDateTime.parse("2026-06-03T17:10:58Z"));
        assertThat(result.getFromParticipantId())
                .isEqualTo("g.ru.cbrdc.prt.depo.66666666-6666-4666-8666-666666666666");
        assertThat(result.getToParticipantId())
                .isEqualTo("g.ru.cbrdc.prt.org.08da3ed7-0bae-4033-9012-1178386a6915");
        assertThat(result.getOperationId()).isEqualTo(UUID.fromString("d43beeea-7c03-4927-9710-160dd5a363c6"));
        assertThat(result.getTotalAmount()).isEqualByComparingTo("11.00");
        assertThat(result.getTotalAmountCurrency()).isEqualTo("RUB");
        assertThat(result.getSettlementDateTime()).isEqualTo(OffsetDateTime.parse("2026-06-03T17:10:56Z"));
        assertThat(result.getSellerWalletId())
                .isEqualTo("g.ru.cbrdc.wlt.clt.8717d75a-9eb5-44af-b7c4-be862d1f5156");
        assertThat(result.getSellerBankAccountNumber()).isEqualTo("40702810200014330308");
        assertThat(result.getSellerBankAccountScheme()).isEqualTo("BBAN");
    }

    private byte[] xml() {
        return """
                <?xml version="1.0" encoding="UTF-8"?><Document xmlns="urn:iso:std:iso:20022:tech:xsd:cbdc.777.001.04.OrganisationDCSellingNotification_2024.03"><Ntfctn><MsgHdr><MsgId>7e7e2487-0157-49c7-b9dd-ca2a6385fb28</MsgId><CreDt>2026-06-03T17:10:58Z</CreDt><Fr>g.ru.cbrdc.prt.depo.66666666-6666-4666-8666-666666666666</Fr><To>g.ru.cbrdc.prt.org.08da3ed7-0bae-4033-9012-1178386a6915</To><OprId>d43beeea-7c03-4927-9710-160dd5a363c6</OprId></MsgHdr><OprInfAndSts><OprInf><DCXchgOprInf><XchgOprAmt><TtlAmt Ccy="RUB">11.00</TtlAmt></XchgOprAmt><DgtlCcyTrfData><DCSellr><Wllt><Id>g.ru.cbrdc.wlt.clt.8717d75a-9eb5-44af-b7c4-be862d1f5156</Id><Bal><TtlAmt Ccy="RUB">9998325.74</TtlAmt><TtlBlckdAmt Ccy="RUB">0.00</TtlBlckdAmt><CurBal Ccy="RUB">9998325.74</CurBal></Bal></Wllt></DCSellr></DgtlCcyTrfData><BkTrfDataXtnded><SellrInf><NtlId><Acct><Id>40702810200014330308</Id><SchmeNm><Prtry>BBAN</Prtry></SchmeNm></Acct></NtlId></SellrInf></BkTrfDataXtnded><SttlmDtTm>2026-06-03T17:10:56Z</SttlmDtTm></DCXchgOprInf></OprInf></OprInfAndSts><RltdMsgHdr><MsgId>fbcb895d-e17b-463a-9f46-3178d654223c</MsgId><CreDt>2026-06-03T17:10:48Z</CreDt><Fr>g.ru.cbrdc.prt.org.08da3ed7-0bae-4033-9012-1178386a6915</Fr><To>g.ru.cbrdc.prt.depo.66666666-6666-4666-8666-666666666666</To><OprId>d43beeea-7c03-4927-9710-160dd5a363c6</OprId></RltdMsgHdr></Ntfctn></Document>
                """.getBytes(StandardCharsets.UTF_8);
    }
}
