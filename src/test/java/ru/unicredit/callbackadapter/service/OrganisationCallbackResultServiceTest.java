package ru.unicredit.callbackadapter.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ru.unicredit.callbackadapter.api.ms.v1.dto.CallbackResultDto;
import ru.unicredit.callbackadapter.api.ms.v1.dto.OrganisationCertRegistrationDto;
import ru.unicredit.callbackadapter.api.ms.v1.dto.OrganisationRegistrationDto;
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
class OrganisationCallbackResultServiceTest {

    @Autowired
    private OrganisationCallbackResultService service;
    @Autowired
    private CallbackResponseRepository callbackResponseRepository;
    @Autowired
    private CallbackErrorRepository callbackErrorRepository;
    @Autowired
    private OrganisationRegistrationRepository organisationRegistrationRepository;
    @Autowired
    private OrganisationCertRegistrationRepository organisationCertRegistrationRepository;

    @Test
    void returnsRegistrationResultForSuccessfulCallback() {
        UUID correlationId = UUID.randomUUID();
        CallbackResponse callbackResponse = saveCallbackResponse(
                CallbackType.OrganisationRegistration,
                CallbackStatus.SUCCESS,
                correlationId
        );
        OrganisationRegistration registration = organisationRegistrationRepository.saveAndFlush(
                OrganisationRegistration.builder()
                        .callbackResponse(callbackResponse)
                        .operationId(UUID.randomUUID())
                        .correlationId(correlationId)
                        .participantId("participant")
                        .participantWalletId("wallet")
                        .organisationId("organisation")
                        .albumVersion("2025.01")
                        .organisationStatus("Registered")
                        .walletStatus("Active")
                        .messageCreationDateTime(OffsetDateTime.parse("2026-01-02T03:04:05Z"))
                        .additionalParameters("{\"key\":\"value\"}")
                        .build()
        );

        CallbackResultDto<?> result = service.getResult(CallbackType.OrganisationRegistration, correlationId);

        assertThat(result.id()).isEqualTo(callbackResponse.getId());
        assertThat(result.callbackType()).isEqualTo(CallbackType.OrganisationRegistration);
        assertThat(result.correlationId()).isEqualTo(correlationId);
        assertThat(result.status()).isEqualTo(CallbackStatus.SUCCESS);
        assertThat(result.error()).isNull();
        assertThat(result.data()).isInstanceOf(OrganisationRegistrationDto.class);
        OrganisationRegistrationDto data = (OrganisationRegistrationDto) result.data();
        assertThat(data.operationId()).isEqualTo(registration.getOperationId());
        assertThat(data.participantWalletId()).isEqualTo("wallet");
        assertThat(data.additionalParameters()).isEqualTo("{\"key\":\"value\"}");
    }

    @Test
    void returnsCertRegistrationResultForSuccessfulCallback() {
        UUID correlationId = UUID.randomUUID();
        CallbackResponse callbackResponse = saveCallbackResponse(
                CallbackType.OrganisationCertRegistration,
                CallbackStatus.SUCCESS,
                correlationId
        );
        OrganisationCertRegistration certRegistration = organisationCertRegistrationRepository.saveAndFlush(
                OrganisationCertRegistration.builder()
                        .callbackResponse(callbackResponse)
                        .operationId(UUID.randomUUID())
                        .correlationId(correlationId)
                        .participantId("participant")
                        .participantWalletId("wallet")
                        .organisationId("organisation")
                        .albumVersion("2024.03")
                        .organisationStatus("Registered")
                        .walletStatus("Active")
                        .agreementNumber("agreement")
                        .agreementDate(LocalDate.parse("2026-01-02"))
                        .dcAccountNumber("dc-account")
                        .additionalInfo("additional")
                        .messageCreationDateTime(OffsetDateTime.parse("2026-01-02T03:04:05Z"))
                        .additionalParameters("{\"key\":\"value\"}")
                        .build()
        );

        CallbackResultDto<?> result = service.getResult(CallbackType.OrganisationCertRegistration, correlationId);

        assertThat(result.status()).isEqualTo(CallbackStatus.SUCCESS);
        assertThat(result.error()).isNull();
        assertThat(result.data()).isInstanceOf(OrganisationCertRegistrationDto.class);
        OrganisationCertRegistrationDto data = (OrganisationCertRegistrationDto) result.data();
        assertThat(data.agreementNumber()).isEqualTo(certRegistration.getAgreementNumber());
        assertThat(data.dcAccountNumber()).isEqualTo("dc-account");
        assertThat(data.additionalInfo()).isEqualTo("additional");
    }

    @Test
    void returnsErrorResultWhenCallbackStatusIsError() {
        UUID correlationId = UUID.randomUUID();
        CallbackResponse callbackResponse = saveCallbackResponse(
                CallbackType.OrganisationRegistration,
                CallbackStatus.ERROR,
                correlationId
        );
        callbackErrorRepository.saveAndFlush(CallbackError.builder()
                .callbackResponse(callbackResponse)
                .operationId(UUID.randomUUID())
                .correlationId(correlationId)
                .callbackType(CallbackType.OrganisationRegistration.name())
                .code("12")
                .pcrCode("I999")
                .message("Ошибка")
                .albumVersion("2025.01")
                .limitInformation("1000.00")
                .operationInformationKv("[{\"key\":\"value\"}]")
                .messageCreationDateTime(OffsetDateTime.parse("2026-01-02T03:04:05Z"))
                .additionalParameters("{\"key\":\"value\"}")
                .build());

        CallbackResultDto<?> result = service.getResult(CallbackType.OrganisationRegistration, correlationId);

        assertThat(result.status()).isEqualTo(CallbackStatus.ERROR);
        assertThat(result.data()).isNull();
        assertThat(result.error()).isNotNull();
        assertThat(result.error().code()).isEqualTo("12");
        assertThat(result.error().callbackType()).isEqualTo(CallbackType.OrganisationRegistration.name());
    }

    @Test
    void throwsNotFoundWhenCallbackResponseIsMissing() {
        UUID correlationId = UUID.randomUUID();

        assertThatThrownBy(() -> service.getResult(CallbackType.OrganisationRegistration, correlationId))
                .isInstanceOf(ResponseStatusException.class)
                .extracting(ex -> ((ResponseStatusException) ex).getStatusCode())
                .isEqualTo(HttpStatus.NOT_FOUND);
    }

    @Test
    void throwsWhenSuccessfulRegistrationPayloadIsMissing() {
        UUID correlationId = UUID.randomUUID();
        saveCallbackResponse(CallbackType.OrganisationRegistration, CallbackStatus.SUCCESS, correlationId);

        assertThatThrownBy(() -> service.getResult(CallbackType.OrganisationRegistration, correlationId))
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("Organisation registration payload is missing");
    }

    @Test
    void throwsWhenErrorPayloadIsMissing() {
        UUID correlationId = UUID.randomUUID();
        saveCallbackResponse(CallbackType.OrganisationRegistration, CallbackStatus.ERROR, correlationId);

        assertThatThrownBy(() -> service.getResult(CallbackType.OrganisationRegistration, correlationId))
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("Callback error payload is missing");
    }

    private CallbackResponse saveCallbackResponse(
            CallbackType callbackType,
            CallbackStatus status,
            UUID correlationId) {
        return callbackResponseRepository.saveAndFlush(CallbackResponse.builder()
                .callbackType(callbackType)
                .referenceId("reference")
                .correlationId(correlationId)
                .status(status)
                .albumVersion("2025.01")
                .payload("{}")
                .build());
    }
}
