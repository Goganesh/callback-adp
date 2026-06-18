package ru.unicredit.callbackadapter.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import ru.unicredit.callbackadapter.config.CbdcMessageValidationProperties;
import ru.unicredit.callbackadapter.entity.CallbackType;

class CbdcMessageValidationServiceTest {

    private final CbdcMessageValidationService service = new CbdcMessageValidationService(properties());

    @Test
    void throwsBadRequestWhenSchemaIsNotConfiguredForAlbumVersion() {
        byte[] xml = "<Document/>".getBytes(StandardCharsets.UTF_8);

        assertThatThrownBy(() -> service.validateDecodedXml(
                CallbackType.OrganisationSellingDC,
                "2025.01",
                xml))
                .isInstanceOf(ResponseStatusException.class)
                .satisfies(ex -> {
                    ResponseStatusException responseStatusException = (ResponseStatusException) ex;
                    assertThat(responseStatusException.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
                    assertThat(responseStatusException.getReason())
                            .contains("OrganisationSellingDC")
                            .contains("2025.01");
                });
    }

    private static CbdcMessageValidationProperties properties() {
        CbdcMessageValidationProperties properties = new CbdcMessageValidationProperties();
        properties.setSchemas(List.of(
                schemaMapping(
                        CallbackType.OrganisationBuyingDC,
                        "2024.03",
                        "xsd/cbdc/2024.03/cbdc.777.001.04_OrganisationDCBuyingNotification_2024.03.xsd"),
                schemaMapping(
                        CallbackType.OrganisationSellingDC,
                        "2024.03",
                        "xsd/cbdc/2024.03/cbdc.777.001.04_OrganisationDCSellingNotification_2024.03.xsd"),
                schemaMapping(
                        CallbackType.OrganisationSellingDCPossibilityResponse,
                        "2024.03",
                        "xsd/cbdc/2024.03/cbdc.013.001.04_OrganisationDCSellingPossibilityResponse_2024.03.xsd")));
        return properties;
    }

    private static CbdcMessageValidationProperties.SchemaMapping schemaMapping(
            CallbackType callbackType,
            String albumVersion,
            String path) {
        CbdcMessageValidationProperties.SchemaMapping schemaMapping =
                new CbdcMessageValidationProperties.SchemaMapping();
        schemaMapping.setCallbackType(callbackType);
        schemaMapping.setAlbumVersion(albumVersion);
        schemaMapping.setPath(path);
        return schemaMapping;
    }
}
