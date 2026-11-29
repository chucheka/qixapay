package com.qixapay.core_banking_engine.entities;

import com.qixapay.core_banking_engine.enums.OrganizationStatus;
import com.qixapay.core_banking_engine.enums.OrganizationType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "organizations")
@Getter
@Setter
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Organization extends BaseEntity{

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private OrganizationType type;

    @Column(name = "legal_name", nullable = false)
    private String legalName;

    @Column(name = "country", nullable = false, length = 2, columnDefinition = "char(2)")
    private String country;

    @Builder.Default
    @Column(name = "kyc_tier", nullable = false)
    private int kycTier = 0;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    @Column(name = "status", nullable = false)
    private OrganizationStatus status = OrganizationStatus.PENDING;
}
