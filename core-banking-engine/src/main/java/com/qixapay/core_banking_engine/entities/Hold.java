package com.qixapay.core_banking_engine.entities;

import com.qixapay.core_banking_engine.enums.HoldPurpose;
import com.qixapay.core_banking_engine.enums.HoldState;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.SuperBuilder;

import java.math.BigInteger;
import java.time.LocalDateTime;


@Entity
@Table(name = "holds")
@Getter
@Setter
@SuperBuilder
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Hold extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "org_id", nullable = false)
    private Organization organization;

    /** The customer's 'available' account */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

    /** FK to assets.code */
    @Column(name = "asset", nullable = false)
    private String asset;

    @Column(name = "amount", nullable = false, precision = 38, scale = 0)
    private BigInteger amount;

    /** Can differ from amount, for example a card tip */
    @Column(name = "captured_amount", precision = 38, scale = 0)
    private BigInteger capturedAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "purpose", nullable = false)
    private HoldPurpose purpose;

    /** Cash-out id, payout order id, or authorization id */
    @Column(name = "reference_id", nullable = false)
    private String referenceId;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    @Column(name = "state", nullable = false)
    private HoldState state = HoldState.ACTIVE;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "place_entry_id")
    private JournalEntry placeEntry;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "resolve_entry_id")
    private JournalEntry resolveEntry;

    @Column(name = "reference", nullable = false, unique = true)
    private String reference;

    @Column(name = "expires_at")
    private LocalDateTime expiresAt;

    @Column(name = "resolved_at")
    private LocalDateTime resolvedAt;
}