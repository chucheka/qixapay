package com.qixapay.core_banking_engine.entities;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigInteger;

@Entity
@Table(name = "tier_limits")
@Getter
@Setter
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class TierLimit extends BaseEntity {

    @Column(name = "tier", nullable = false, updatable = false)
    private Integer tier;

    @Column(name = "per_tx_limit", nullable = false, precision = 38, scale = 0)
    private BigInteger perTxLimit;

    @Column(name = "daily_limit", nullable = false, precision = 38, scale = 0)
    private BigInteger dailyLimit;

    @Column(name = "monthly_limit", nullable = false, precision = 38, scale = 0)
    private BigInteger monthlyLimit;
}