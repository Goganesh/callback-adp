package ru.unicredit.callbackadapter.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import ru.unicredit.callbackadapter.api.callback.v4.dto.AgreementData;
import ru.unicredit.callbackadapter.api.callback.v4.dto.CallbackErrorResponse;
import ru.unicredit.callbackadapter.api.callback.v4.dto.OperationInformation;
import ru.unicredit.callbackadapter.api.callback.v4.dto.OrganisationCertRegistrationResponse;
import ru.unicredit.callbackadapter.api.callback.v4.dto.OrganisationStatus;
import ru.unicredit.callbackadapter.api.callback.v4.dto.OrganisationWalletResponse;
import ru.unicredit.callbackadapter.api.callback.v4.dto.WalletStatus;
import ru.unicredit.callbackadapter.api.callback.v4.dto.album.ErrorAlbumVersion;
import ru.unicredit.callbackadapter.api.callback.v4.dto.album.OrganizationCertRegistrationAlbumVersion;
import ru.unicredit.callbackadapter.api.callback.v4.dto.album.OrganizationRegistrationAlbumVersion;
import ru.unicredit.callbackadapter.entity.CallbackError;
import ru.unicredit.callbackadapter.entity.CallbackResponse;
import ru.unicredit.callbackadapter.entity.CallbackStatus;
import ru.unicredit.callbackadapter.entity.CallbackType;
import ru.unicredit.callbackadapter.entity.OrganisationCertRegistration;
import ru.unicredit.callbackadapter.entity.OrganisationRegistration;
import ru.unicredit.callbackadapter.repository.CallbackErrorRepository;
import ru.unicredit.callbackadapter.repository.CallbackResponseRepository;
import ru.unicredit.callbackadapter.repository.OrganisationCertRegistrationRepository;
import ru.unicredit.callbackadapter.repository.OrganisationRegistrationRepository;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class CallbackResponseServiceTest {

    @Autowired
    private CallbackResponseService service;
    @Autowired
    private CallbackResponseRepository callbackResponseRepository;
    @Autowired
    private OrganisationRegistrationRepository organisationRegistrationRepository;
    @Autowired
    private OrganisationCertRegistrationRepository organisationCertRegistrationRepository;
    @Autowired
    private CallbackErrorRepository callbackErrorRepository;

    @Test
    void savesRegistrationOrganisationCallbackResponseAndPayload() {
        OrganisationWalletResponse payload = organisationWalletResponse();

        service.saveRegistrationOrganisation("reference-id", payload);

        CallbackResponse callbackResponse = callbackResponse(
                CallbackType.OrganisationRegistration,
                payload.correlationId()
        );
        assertThat(callbackResponse.getCallbackType()).isEqualTo(CallbackType.OrganisationRegistration);
        assertThat(callbackResponse.getReferenceId()).isEqualTo("reference-id");
        assertThat(callbackResponse.getStatus()).isEqualTo(CallbackStatus.SUCCESS);
        assertThat(callbackResponse.getAlbumVersion()).isEqualTo("2025.01");
        assertThat(callbackResponse.getPayload()).contains(
                "\"participantId\":\"participant\"",
                "\"albumVersion\":\"2025.01\""
        );

        OrganisationRegistration registration = organisationRegistrationRepository
                .findByCallbackResponseId(callbackResponse.getId())
                .orElseThrow();
        assertThat(registration.getOperationId()).isEqualTo(payload.operationId());
        assertThat(registration.getCorrelationId()).isEqualTo(payload.correlationId());
        assertThat(registration.getParticipantId()).isEqualTo("participant");
        assertThat(registration.getParticipantWalletId()).isEqualTo("wallet");
        assertThat(registration.getOrganisationId()).isEqualTo("organisation");
        assertThat(registration.getAlbumVersion()).isEqualTo("2025.01");
        assertThat(registration.getOrganisationStatus()).isEqualTo("Registered");
        assertThat(registration.getWalletStatus()).isEqualTo("Active");
        assertThat(registration.getMessageCreationDateTime()).isEqualTo(payload.messageCreationDateTime());
        assertThat(registration.getAdditionalParameters()).isEqualTo("{\"source\":\"test\"}");
    }

    @Test
    void savesOrganisationCertRegistrationCallbackResponseAndPayload() {
        OrganisationCertRegistrationResponse payload = organisationCertRegistrationResponse();

        service.saveOrganisationCertRegistration("reference-id", payload);

        CallbackResponse callbackResponse = callbackResponse(
                CallbackType.OrganisationCertRegistration,
                payload.correlationId()
        );
        assertThat(callbackResponse.getCallbackType()).isEqualTo(CallbackType.OrganisationCertRegistration);
        assertThat(callbackResponse.getReferenceId()).isEqualTo("reference-id");
        assertThat(callbackResponse.getStatus()).isEqualTo(CallbackStatus.SUCCESS);
        assertThat(callbackResponse.getAlbumVersion()).isEqualTo("2024.03");
        assertThat(callbackResponse.getPayload()).contains(
                "\"agreementNumber\":\"agreement\"",
                "\"albumVersion\":\"2024.03\""
        );

        OrganisationCertRegistration certRegistration = organisationCertRegistrationRepository
                .findByCallbackResponseId(callbackResponse.getId())
                .orElseThrow();
        assertThat(certRegistration.getOperationId()).isEqualTo(payload.operationId());
        assertThat(certRegistration.getCorrelationId()).isEqualTo(payload.correlationId());
        assertThat(certRegistration.getParticipantId()).isEqualTo("participant");
        assertThat(certRegistration.getParticipantWalletId()).isEqualTo("wallet");
        assertThat(certRegistration.getOrganisationId()).isEqualTo("organisation");
        assertThat(certRegistration.getAlbumVersion()).isEqualTo("2024.03");
        assertThat(certRegistration.getOrganisationStatus()).isEqualTo("Registered");
        assertThat(certRegistration.getWalletStatus()).isEqualTo("Active");
        assertThat(certRegistration.getAgreementNumber()).isEqualTo("agreement");
        assertThat(certRegistration.getAgreementDate()).isEqualTo(LocalDate.parse("2026-01-02"));
        assertThat(certRegistration.getDcAccountNumber()).isEqualTo("dc-account");
        assertThat(certRegistration.getAdditionalInfo()).isEqualTo("additional");
        assertThat(certRegistration.getMessageCreationDateTime()).isEqualTo(payload.messageCreationDateTime());
        assertThat(certRegistration.getAdditionalParameters()).isEqualTo("{\"source\":\"test\"}");
    }

    @Test
    void savesCallbackErrorResponseAndPayload() {
        CallbackErrorResponse payload = callbackErrorResponse();

        service.saveCallbackError("reference-id", payload);

        CallbackResponse callbackResponse = callbackResponse(
                CallbackType.OrganisationRegistration,
                payload.correlationId()
        );
        assertThat(callbackResponse.getCallbackType()).isEqualTo(CallbackType.OrganisationRegistration);
        assertThat(callbackResponse.getReferenceId()).isEqualTo("reference-id");
        assertThat(callbackResponse.getStatus()).isEqualTo(CallbackStatus.ERROR);
        assertThat(callbackResponse.getAlbumVersion()).isEqualTo("2025.01");
        assertThat(callbackResponse.getPayload()).contains(
                "\"callbackType\":\"OrganisationRegistration\"",
                "\"albumVersion\":\"2025.01\""
        );

        CallbackError error = callbackErrorRepository
                .findByCallbackResponseId(callbackResponse.getId())
                .orElseThrow();
        assertThat(error.getOperationId()).isEqualTo(payload.operationId());
        assertThat(error.getCorrelationId()).isEqualTo(payload.correlationId());
        assertThat(error.getCallbackType()).isEqualTo(CallbackType.OrganisationRegistration.name());
        assertThat(error.getCode()).isEqualTo("12");
        assertThat(error.getPcrCode()).isEqualTo("I999");
        assertThat(error.getMessage()).isEqualTo("Ошибка");
        assertThat(error.getAlbumVersion()).isEqualTo("2025.01");
        assertThat(error.getLimitInformation()).isEqualTo("1000.00");
        assertThat(error.getOperationInformationKv()).contains(
                "\"key\":\"operationKey\"",
                "\"itemName\":\"operationName\"",
                "\"value\":\"operationValue\""
        );
        assertThat(error.getMessageCreationDateTime()).isEqualTo(payload.messageCreationDateTime());
        assertThat(error.getAdditionalParameters()).isEqualTo("{\"source\":\"test\"}");
    }

    private CallbackResponse callbackResponse(CallbackType callbackType, UUID correlationId) {
        return callbackResponseRepository.findByCallbackTypeAndCorrelationId(callbackType, correlationId)
                .orElseThrow();
    }

    private OrganisationWalletResponse organisationWalletResponse() {
        return new OrganisationWalletResponse(
                UUID.randomUUID(),
                UUID.randomUUID(),
                "participant",
                "wallet",
                "organisation",
                OrganizationRegistrationAlbumVersion.ALBUM_2025_01,
                OrganisationStatus.REGISTERED,
                WalletStatus.ACTIVE,
                OffsetDateTime.parse("2026-01-02T03:04:05Z"),
                additionalParameters()
        );
    }

    private OrganisationCertRegistrationResponse organisationCertRegistrationResponse() {
        return new OrganisationCertRegistrationResponse(
                UUID.randomUUID(),
                UUID.randomUUID(),
                "participant",
                "wallet",
                "organisation",
                OrganizationCertRegistrationAlbumVersion.ALBUM_2024_03,
                OrganisationStatus.REGISTERED,
                WalletStatus.ACTIVE,
                new AgreementData("agreement", LocalDate.parse("2026-01-02"), "dc-account"),
                "additional",
                OffsetDateTime.parse("2026-01-02T03:04:05Z"),
                additionalParameters()
        );
    }

    private CallbackErrorResponse callbackErrorResponse() {
        return new CallbackErrorResponse(
                UUID.randomUUID(),
                UUID.randomUUID(),
                CallbackType.OrganisationRegistration,
                "12",
                "I999",
                "Ошибка",
                ErrorAlbumVersion.ALBUM_2025_01,
                "1000.00",
                List.of(new OperationInformation("operationKey", "operationName", "operationValue")),
                OffsetDateTime.parse("2026-01-02T03:04:05Z"),
                additionalParameters()
        );
    }

    private HashMap<String, String> additionalParameters() {
        HashMap<String, String> additionalParameters = new HashMap<>();
        additionalParameters.put("source", "test");
        return additionalParameters;
    }
}
