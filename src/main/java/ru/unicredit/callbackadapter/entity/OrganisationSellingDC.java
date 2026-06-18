package ru.unicredit.callbackadapter.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;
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
@Table(name = "organisation_selling_dc")
public class OrganisationSellingDC extends AuditEntity {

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

    @Column(name = "total_amount", nullable = false, precision = 18, scale = 2)
    private BigDecimal totalAmount;

    @Column(name = "total_amount_currency", nullable = false, length = 3)
    private String totalAmountCurrency;

    @Column(name = "settlement_date_time", nullable = false)
    private OffsetDateTime settlementDateTime;

    @Column(name = "seller_wallet_id", nullable = false, length = 256)
    private String sellerWalletId;

    @Column(name = "seller_bank_account_number", nullable = false, length = 20)
    private String sellerBankAccountNumber;

    @Column(name = "seller_bank_account_scheme", nullable = false, length = 16)
    private String sellerBankAccountScheme;
}
