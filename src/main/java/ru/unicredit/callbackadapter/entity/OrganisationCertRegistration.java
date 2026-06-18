package ru.unicredit.callbackadapter.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "organisation_cert_registration")
public class OrganisationCertRegistration extends AuditEntity {

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "callback_response_id", nullable = false)
    private CallbackResponse callbackResponse;

    @Column(name = "operation_id", nullable = false)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    private UUID operationId;

    @Column(name = "correlation_id", nullable = false)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    private UUID correlationId;

    @Column(name = "participant_id", nullable = false, length = 256)
    private String participantId;

    @Column(name = "participant_wallet_id", nullable = false, length = 256)
    private String participantWalletId;

    @Column(name = "organisation_id", nullable = false, length = 128)
    private String organisationId;

    @Column(name = "album_version", nullable = false, length = 32)
    private String albumVersion;

    @Column(name = "organisation_status", nullable = false, length = 64)
    private String organisationStatus;

    @Column(name = "wallet_status", nullable = false, length = 64)
    private String walletStatus;

    @Column(name = "agreement_number", nullable = false, length = 128)
    private String agreementNumber;

    @Column(name = "agreement_date", nullable = false)
    private LocalDate agreementDate;

    @Column(name = "dc_account_number", nullable = false, length = 64)
    private String dcAccountNumber;

    @Column(name = "additional_info", length = 1024)
    private String additionalInfo;

    @Column(name = "message_creation_date_time", nullable = false)
    private OffsetDateTime messageCreationDateTime;

    @Lob
    @Column(name = "additional_parameters")
    private String additionalParameters;
}
