package com.qixapay.core_banking_engine.entities;

import com.qixapay.core_banking_engine.enums.DepositCreditState;
import com.qixapay.core_banking_engine.enums.DepositFinality;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.SuperBuilder;

import java.time.LocalDateTime;

@Entity
@Table(name = "deposit_credits")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class DepositCredit extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "deposit_id", nullable = false)
    private Deposit deposit;

    @Column(name = "block_hash", nullable = false, columnDefinition = "bytea")
    private byte[] blockHash;

    @Column(name = "block_number", nullable = false)
    private Long blockNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "finality_at_credit", nullable = false)
    private DepositFinality finalityAtCredit;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "credit_entry_id", nullable = false)
    private JournalEntry creditEntry;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reversal_entry_id")
    private JournalEntry reversalEntry;

    @Enumerated(EnumType.STRING)
    @Column(name = "state", nullable = false)
    private DepositCreditState state;

    @Column(name = "credited_at", nullable = false)
    private LocalDateTime creditedAt;

    @Column(name = "reversed_at")
    private LocalDateTime reversedAt;
}