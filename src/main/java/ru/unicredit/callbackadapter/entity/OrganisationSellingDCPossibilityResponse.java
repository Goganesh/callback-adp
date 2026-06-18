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
@Table(name = "organisation_selling_dc_possibility_response")
public class OrganisationSellingDCPossibilityResponse extends AuditEntity {

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "callback_response_id", nullable = false)
    private CallbackResponse callbackResponse;

    @Column(name = "message_id", nullable = false)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    private UUID messageId;

    @Column(name = "message_creation_date_time", nullable = false)
    private OffsetDateTime messageCreationDateTime;

    @Column(name = "from_participant_id", nullable = false, length = 256)
    private String fromParticipantId;

    @Column(name = "to_participant_id", nullable = false, length = 256)
    private String toParticipantId;

    @Column(name = "operation_id", nullable = false)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    private UUID operationId;

    @Lob
    @Column(name = "model_data", nullable = false)
    private byte[] model;

    @Column(name = "related_message_id", nullable = false)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    private UUID relatedMessageId;

    @Column(name = "related_message_creation_date_time", nullable = false)
    private OffsetDateTime relatedMessageCreationDateTime;

    @Column(name = "related_from_participant_id", nullable = false, length = 256)
    private String relatedFromParticipantId;

    @Column(name = "related_to_participant_id", nullable = false, length = 256)
    private String relatedToParticipantId;

    @Column(name = "related_operation_id", nullable = false)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    private UUID relatedOperationId;
}
