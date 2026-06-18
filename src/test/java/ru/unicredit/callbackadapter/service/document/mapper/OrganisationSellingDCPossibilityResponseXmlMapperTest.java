package ru.unicredit.callbackadapter.service.document.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.charset.StandardCharsets;
import java.time.OffsetDateTime;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import ru.unicredit.callbackadapter.entity.CallbackResponse;
import ru.unicredit.callbackadapter.entity.OrganisationSellingDCPossibilityResponse;

class OrganisationSellingDCPossibilityResponseXmlMapperTest {

    private final OrganisationSellingDCPossibilityResponseXmlMapper mapper =
            new OrganisationSellingDCPossibilityResponseXmlMapper();

    @Test
    void mapsOrganisationSellingDcPossibilityResponseXmlToEntity() {
        CallbackResponse callbackResponse = CallbackResponse.builder().build();

        OrganisationSellingDCPossibilityResponse result = mapper.toEntity(xml(), callbackResponse);

        assertThat(result.getCallbackResponse()).isSameAs(callbackResponse);
        assertThat(result.getMessageId()).isEqualTo(UUID.fromString("351f2abf-911d-4ba2-9228-a00883b09891"));
        assertThat(result.getMessageCreationDateTime()).isEqualTo(OffsetDateTime.parse("2026-06-04T13:07:27Z"));
        assertThat(result.getFromParticipantId())
                .isEqualTo("g.ru.cbrdc.prt.depo.66666666-6666-4666-8666-666666666666");
        assertThat(result.getToParticipantId())
                .isEqualTo("g.ru.cbrdc.prt.org.78af8991-d538-4af7-b211-d5149bbea827");
        assertThat(result.getOperationId()).isEqualTo(UUID.fromString("02a6a831-5362-4f4e-b698-54599765c374"));
        assertThat(new String(result.getModel(), StandardCharsets.UTF_8))
                .startsWith("<?xml version=\"1.0\" encoding=\"UTF-8\"?><Document");
        assertThat(result.getRelatedMessageId()).isEqualTo(UUID.fromString("8cdaea83-d8fa-4588-b735-651e6d469c7d"));
        assertThat(result.getRelatedMessageCreationDateTime()).isEqualTo(OffsetDateTime.parse("2026-06-04T13:07:20Z"));
        assertThat(result.getRelatedFromParticipantId())
                .isEqualTo("g.ru.cbrdc.prt.org.78af8991-d538-4af7-b211-d5149bbea827");
        assertThat(result.getRelatedToParticipantId())
                .isEqualTo("g.ru.cbrdc.prt.depo.66666666-6666-4666-8666-666666666666");
        assertThat(result.getRelatedOperationId())
                .isEqualTo(UUID.fromString("02a6a831-5362-4f4e-b698-54599765c374"));
    }

    private byte[] xml() {
        return """
                <?xml version="1.0" encoding="UTF-8"?><Document xmlns="urn:iso:std:iso:20022:tech:xsd:cbdc.013.001.04.OrganisationDCSellingPossibilityResponse_2024.03"><DCTxPssbltyRspn><MsgHdr><MsgId>351f2abf-911d-4ba2-9228-a00883b09891</MsgId><CreDt>2026-06-04T13:07:27Z</CreDt><Fr>g.ru.cbrdc.prt.depo.66666666-6666-4666-8666-666666666666</Fr><To>g.ru.cbrdc.prt.org.78af8991-d538-4af7-b211-d5149bbea827</To><OprId>02a6a831-5362-4f4e-b698-54599765c374</OprId></MsgHdr><Mdl>PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiPz48RG9jdW1lbnQgeG1sbnM9InVybjppc286c3RkOmlzbzoyMDAyMjp0ZWNoOnhzZDpjYmRjLjAwMi4wMDEuMDQuT3JnYW5pc2F0aW9uRENTZWxsaW5nUmVxdWVzdF8yMDI0LjAzIj48RENYY2hnPjxNc2dIZHI+PE1zZ0lkPmFiN2ZkNTZlLWJhMDQtNGQzOS04ZjYwLTVhNTBhMDhlMTAxZDwvTXNnSWQ+PENyZUR0PjIwMjYtMDYtMDRUMTM6MDc6MjdaPC9DcmVEdD48RnI+Zy5ydS5jYnJkYy5wcnQub3JnLjc4YWY4OTkxLWQ1MzgtNGFmNy1iMjExLWQ1MTQ5YmJlYTgyNzwvRnI+PFRvPmcucnUuY2JyZGMucHJ0LmRlcG8uNjY2NjY2NjYtNjY2Ni00NjY2LTg2NjYtNjY2NjY2NjY2NjY2PC9Ubz48T3BySWQ+MDJhNmE4MzEtNTM2Mi00ZjRlLWI2OTgtNTQ1OTk3NjVjMzc0PC9PcHJJZD48L01zZ0hkcj48RENYY2hnT3BySW5mPjxYY2hnT3ByQW10PjxUdGxBbXQgQ2N5PSJSVUIiPjEuMDA8L1R0bEFtdD48L1hjaGdPcHJBbXQ+PERndGxDY3lUcmZEYXRhPjxEQ0J1eXI+PElkPjxGaW5JbnRybXlJZD5nLnJ1LmNicmRjLnBydC5maS40NGYzZTVlNS05NDMzLTQ2NzUtYmU1MS00YmJlOTNkMmNkZDM8L0ZpbkludHJteUlkPjwvSWQ+PFdsbHQ+PElkPmcucnUuY2JyZGMud2x0LmZpLjQ4NzMxMGUxLTZmNjYtNDU2OC1iM2YyLTZiNTY4OGFjMjU5ZjwvSWQ+PERDQWNjdE5iPjxJZD4zMDUwMTgxMDIwMDAwMDAwMDA0NDwvSWQ+PC9EQ0FjY3ROYj48L1dsbHQ+PC9EQ0J1eXI+PERDU2VsbHI+PElkPjxDbG50SWQ+PE9yZ0lkPmcucnUuY2JyZGMucHJ0Lm9yZy43OGFmODk5MS1kNTM4LTRhZjctYjIxMS1kNTE0OWJiZWE4Mjc8L09yZ0lkPjwvQ2xudElkPjwvSWQ+PFdsbHQ+PElkPmcucnUuY2JyZGMud2x0LmNsdC5kODBmYjZiOS0yMjc2LTQ1ZjAtYTg3Ny0xMjFlMDQ2YjIwNmU8L0lkPjxEQ0FjY3ROYj48SWQ+NDA3MDI4MTA5MDAwMDAwMDE0MDQ8L0lkPjwvRENBY2N0TmI+PC9XbGx0PjwvRENTZWxscj48SW50cm15PmcucnUuY2JyZGMucHJ0LmZpLjQ0ZjNlNWU1LTk0MzMtNDY3NS1iZTUxLTRiYmU5M2QyY2RkMzwvSW50cm15PjwvRGd0bENjeVRyZkRhdGE+PEJrVHJmRGF0YVh0bmRlZD48U2VsbHJJbmY+PE50bElkPjxBY2N0PjxJZD40MDcwMjgxMDQwMDAxNDQyODg4NzwvSWQ+PFNjaG1lTm0+PFBydHJ5PkJCQU48L1BydHJ5PjwvU2NobWVObT48L0FjY3Q+PFN2Y3I+PENsclN5c0lkPjxDZD5SVUNCQzwvQ2Q+PC9DbHJTeXNJZD48TW1iSWQ+MDQ0NTI1OTc0PC9NbWJJZD48L1N2Y3I+PC9OdGxJZD48L1NlbGxySW5mPjwvQmtUcmZEYXRhWHRuZGVkPjwvRENYY2hnT3BySW5mPjxETERnc3Q+PFJjcmQ+K1FMREVvQ0VBY25EZ0pSbm9QeUR3UWlKL0FFdVlSb1ljV2JiakRuTm1wU2QvNHErQUJSaEFsZWppMTZCT0s1TVI1eEFESUM1QWtSV3dNREtBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQU1BQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUJJQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFCa0FBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQVVBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQmdBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUhnQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFEZG5MbkoxTG1OaWNtUmpMbmRzZEM1amJIUXVaRGd3Wm1JMllqa3RNakkzTmkwME5XWXdMV0U0TnpjdE1USXhaVEEwTm1JeU1EWmxBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQURabkxuSjFMbU5pY21SakxuZHNkQzVtYVM0ME9EY3pNVEJsTVMwMlpqWTJMVFExTmpndFlqTm1NaTAyWWpVMk9EaGhZekkxT1dZQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBRGRuTG5KMUxtTmljbVJqTG5CeWRDNXZjbWN1TnpoaFpqZzVPVEV0WkRVek9DMDBZV1kzTFdJeU1URXRaRFV4TkRsaVltVmhPREkzQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFEWm5MbkoxTG1OaWNtUmpMbkJ5ZEM1bWFTNDBOR1l6WlRWbE5TMDVORE16TFRRMk56VXRZbVUxTVMwMFltSmxPVE5rTW1Oa1pETUFBQUFBQUFBQUFBQUFwR0ZpTjJaa05UWmxMV0poTURRdE5HUXpPUzA0WmpZd0xUVmhOVEJoTURobE1UQXhaS1F3TW1FMllUZ3pNUzAxTXpZeUxUUm1OR1V0WWpZNU9DMDFORFU1T1RjMk5XTXpOelE9PC9SY3JkPjwvRExEZ3N0PjwvRENYY2hnPjwvRG9jdW1lbnQ+</Mdl><RltdMsgHdr><MsgId>8cdaea83-d8fa-4588-b735-651e6d469c7d</MsgId><CreDt>2026-06-04T13:07:20Z</CreDt><Fr>g.ru.cbrdc.prt.org.78af8991-d538-4af7-b211-d5149bbea827</Fr><To>g.ru.cbrdc.prt.depo.66666666-6666-4666-8666-666666666666</To><OprId>02a6a831-5362-4f4e-b698-54599765c374</OprId></RltdMsgHdr></DCTxPssbltyRspn></Document>
                """.getBytes(StandardCharsets.UTF_8);
    }
}
