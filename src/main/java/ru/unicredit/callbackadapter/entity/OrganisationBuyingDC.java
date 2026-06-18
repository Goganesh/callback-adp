package ru.unicredit.callbackadapter.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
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
@Table(name = "organisation_buying_dc")
public class OrganisationBuyingDC extends AuditEntity {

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

    @Column(name = "buyer_organisation_id", length = 256)
    private String buyerOrganisationId;

    @Column(name = "buyer_wallet_id", nullable = false, length = 256)
    private String buyerWalletId;

    @Column(name = "buyer_dc_account_number", length = 20)
    private String buyerDcAccountNumber;

    @Column(name = "seller_financial_intermediary_id", length = 256)
    private String sellerFinancialIntermediaryId;

    @Column(name = "seller_wallet_id", length = 256)
    private String sellerWalletId;

    @Column(name = "seller_dc_account_number", length = 20)
    private String sellerDcAccountNumber;

    @Column(name = "intermediary_id", length = 256)
    private String intermediaryId;

    @Column(name = "buyer_bank_account_number", nullable = false, length = 20)
    private String buyerBankAccountNumber;

    @Column(name = "buyer_bank_account_scheme", nullable = false, length = 16)
    private String buyerBankAccountScheme;

    @Column(name = "buyer_bank_clearing_system", length = 5)
    private String buyerBankClearingSystem;

    @Column(name = "buyer_bank_member_id", length = 9)
    private String buyerBankMemberId;

    @Lob
    @Column(name = "dl_digest_record")
    private String dlDigestRecord;

    @Lob
    @Column(name = "dl_digest_signature")
    private String dlDigestSignature;
}
