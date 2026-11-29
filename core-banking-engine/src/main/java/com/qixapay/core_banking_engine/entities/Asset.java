package com.qixapay.core_banking_engine.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.SuperBuilder;

@Getter
@Entity
@Table(name = "assets")
@SuperBuilder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Asset extends BaseEntity{

    @Column(name = "code", nullable = false, unique = true, updatable = false)
    private String code;

    @Column(name = "decimals", nullable = false)
    private Integer decimals;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = Boolean.TRUE;

    @Column(name = "symbol", nullable = false)
    private String symbol;

    @Column(name = "numeric_code", nullable = false)
    private String numericCode;
}
