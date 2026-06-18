package ru.unicredit.callbackadapter.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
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
@Table(name = "callback_error")
public class CallbackError extends AuditEntity {

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "callback_response_id", nullable = false)
    private CallbackResponse callbackResponse;

    @Column(name = "operation_id")
    @JdbcTypeCode(SqlTypes.VARCHAR)
    private UUID operationId;

    @Column(name = "correlation_id", nullable = false)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    private UUID correlationId;

    @Column(name = "callback_type", nullable = false, length = 128)
    private String callbackType;

    @Column(name = "code", nullable = false, length = 64)
    private String code;

    @Column(name = "pcr_code", length = 64)
    private String pcrCode;

    @Lob
    @Column(name = "error_message", nullable = false)
    private String message;

    @Column(name = "album_version", length = 32)
    private String albumVersion;

    @Column(name = "limit_information", length = 256)
    private String limitInformation;

    @Lob
    @Column(name = "operation_information_kv")
    private String operationInformationKv;

    @Column(name = "message_creation_date_time")
    private OffsetDateTime messageCreationDateTime;

    @Lob
    @Column(name = "additional_parameters")
    private String additionalParameters;
}
