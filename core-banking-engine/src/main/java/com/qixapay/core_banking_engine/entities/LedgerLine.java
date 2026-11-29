package com.qixapay.core_banking_engine.entities;

import com.qixapay.core_banking_engine.enums.LedgerSide;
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
import lombok.SuperBuilder;

import java.math.BigInteger;

@Entity
@Table(name = "ledger_lines")
@Getter
@SuperBuilder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class LedgerLine extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "entry_id", nullable = false)
    private JournalEntry entry;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

    @Column(name = "asset", nullable = false)
    private String asset;

    @Enumerated(EnumType.STRING)
    @Column(name = "direction", nullable = false)
    private LedgerSide direction;

    @Column(name = "amount", nullable = false, precision = 38, scale = 0)
    private BigInteger amount;
}