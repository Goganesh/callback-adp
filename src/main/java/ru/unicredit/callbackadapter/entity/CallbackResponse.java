package ru.unicredit.callbackadapter.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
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
@Table(name = "callback_response")
public class CallbackResponse extends AuditEntity {

    @Enumerated(EnumType.STRING)
    @Column(name = "callback_type", nullable = false, length = 128)
    private CallbackType callbackType;

    @Column(name = "reference_id", length = 128)
    private String referenceId;

    @Column(name = "correlation_id")
    @JdbcTypeCode(SqlTypes.VARCHAR)
    private UUID correlationId;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 16)
    private CallbackStatus status;

    @Column(name = "album_version", length = 32)
    private String albumVersion;

    @Lob
    @Column(name = "payload", nullable = false)
    private String payload;
}
