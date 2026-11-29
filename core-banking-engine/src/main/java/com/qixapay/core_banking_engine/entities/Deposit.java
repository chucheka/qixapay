package com.qixapay.core_banking_engine.entities;

import com.qixapay.core_banking_engine.enums.DepositState;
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
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.SuperBuilder;

import java.math.BigInteger;
import java.time.LocalDateTime;

@Entity
@Table(name = "deposits")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Deposit extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

    @Column(name = "chain_id", nullable = false)
    private Long chainId;

    @Column(name = "tx_hash", nullable = false, columnDefinition = "bytea")
    private byte[] txHash;

    @Column(name = "log_index", nullable = false)
    private int logIndex;

    /** Token contract address */
    @Column(name = "token", nullable = false, columnDefinition = "bytea")
    private byte[] token;

    @Column(name = "from_addr", nullable = false, columnDefinition = "bytea")
    private byte[] fromAddr;

    /** Fits uint256 (78 digits) */
    @Column(name = "amount", nullable = false, precision = 78, scale = 0)
    private BigInteger amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "state", nullable = false)
    private DepositState state;

    @Column(name = "first_seen_at", nullable = false)
    private LocalDateTime firstSeenAt;
}