package com.aegisflow.repository;

import com.aegisflow.entity.LedgerEntry;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data JPA repository for immutable double-entry {@link LedgerEntry} persistence.
 */
public interface LedgerEntryRepository extends JpaRepository<LedgerEntry, UUID> {

    // Fetch deterministic DEBIT/CREDIT pair associated with a single transaction
    List<LedgerEntry> findByTransactionIdOrderByEntryTypeAsc(UUID transactionId);
}

