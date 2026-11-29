package com.qixapay.core_banking_engine.entities;

import com.qixapay.core_banking_engine.enums.JournalEntryType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.SuperBuilder;

@Entity
@Table(name = "journal_entries")
@Getter
@SuperBuilder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class JournalEntry extends BaseEntity {

    @Column(name = "reference", nullable = false, unique = true)
    private String reference;

    @Column(name = "type", nullable = false)
    private JournalEntryType type;

    /** Ties the entry to the customer action that caused it */
    @Column(name = "correlation_id", nullable = false)
    private String correlationId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reversal_of")
    private JournalEntry reversalOf;

    @Column(name = "description", columnDefinition = "text")
    private String description;
}