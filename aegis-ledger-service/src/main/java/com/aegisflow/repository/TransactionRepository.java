package com.aegisflow.repository;

import com.aegisflow.entity.Transaction;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data JPA repository for {@link Transaction} persistence and idempotency-key lookups.
 */
public interface TransactionRepository extends JpaRepository<Transaction, UUID> {

    // Fast-path idempotency lookup and post-collision committed transaction re-fetch
    Optional<Transaction> findByIdempotencyKey(String idempotencyKey);
}

