package com.expenseos.repository;

import com.expenseos.entity.LedgerEntry;
import com.expenseos.enums.LedgerEntryStatus;
import com.expenseos.enums.LedgerEntryType;
import com.expenseos.enums.ReferenceType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LedgerEntryRepository
        extends JpaRepository<LedgerEntry, String> {

    List<LedgerEntry> findByReferenceTypeAndReferenceIdOrderByCreatedAtAsc(
            ReferenceType referenceType,
            String referenceId);

    List<LedgerEntry>
    findByReferenceTypeAndReferenceIdAndEntryTypeOrderByCreatedAtAsc(
            ReferenceType referenceType,
            String referenceId,
            LedgerEntryType entryType
    );

    List<LedgerEntry>
    findByReferenceTypeAndReferenceIdAndEntryTypeAndEntryStatusOrderByCreatedAtAsc(
            ReferenceType referenceType,
            String referenceId,
            LedgerEntryType entryType,
            LedgerEntryStatus entryStatus
    );
}