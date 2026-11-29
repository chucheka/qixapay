package com.qixapay.core_banking_engine.entities;

import com.qixapay.core_banking_engine.enums.AccountStatus;
import com.qixapay.core_banking_engine.enums.AccountType;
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
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "accounts")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Account extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "organizational_id", nullable = false)
    private Organization organization;

    @Column(name = "code", nullable = false, unique = true)
    private String code;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private AccountType type;

    @Column(name = "asset", nullable = false)
    private String asset;

    @Enumerated(EnumType.STRING)
    @Column(name = "normal_side", nullable = false)
    private LedgerSide normalSide;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    @Column(name = "status", nullable = false)
    private AccountStatus status = AccountStatus.OPEN;
}