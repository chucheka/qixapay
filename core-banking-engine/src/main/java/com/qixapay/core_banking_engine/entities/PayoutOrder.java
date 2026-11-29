package com.qixapay.core_banking_engine.entities;

import com.qixapay.core_banking_engine.enums.PayoutPurpose;
import com.qixapay.core_banking_engine.enums.PayoutState;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.SuperBuilder;

import java.math.BigInteger;

@Entity
@Table(name = "payout_orders")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class PayoutOrder extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "org_id", nullable = false)
    private Organization organization;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

    /**
     * Null for treasury payouts
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hold_id")
    private Hold hold;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    @Column(name = "purpose", nullable = false)
    private PayoutPurpose purpose = PayoutPurpose.CUSTOMER;

    @Column(name = "chain_id", nullable = false)
    private Long chainId;

    @Column(name = "token_symbol", nullable = false)
    private String tokenSymbol;

    @Column(name = "to_address", nullable = false)
    private String toAddress;

    @Column(name = "amount", nullable = false, precision = 38, scale = 0)
    private BigInteger amount;

    @Builder.Default
    @Column(name = "platform_fee", nullable = false, precision = 38, scale = 0)
    private BigInteger platformFee = BigInteger.ZERO;

    /**
     * The most the sender may spend
     */
    @Column(name = "max_network_fee", nullable = false, precision = 38, scale = 0)
    private BigInteger maxNetworkFee;

    /**
     * Filled from the final status event
     */
    @Column(name = "network_fee_paid", precision = 38, scale = 0)
    private BigInteger networkFeePaid;

    @Enumerated(EnumType.STRING)
    @Column(name = "state", nullable = false)
    private PayoutState state;

    @Column(name = "tx_hash")
    private String txHash;

    @Column(name = "reference", nullable = false, unique = true)
    private String reference;
}
