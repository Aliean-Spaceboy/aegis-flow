package com.aegisflow.repository;

import com.aegisflow.entity.Account;
import jakarta.persistence.LockModeType;
import jakarta.persistence.QueryHint;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;
import org.springframework.data.repository.query.Param;

/**
 * Spring Data JPA repository for {@link Account} persistence and ordered pessimistic write locking.
 */
public interface AccountRepository extends JpaRepository<Account, UUID> {

    // Default pessimistic lock acquisition timeout in milliseconds
    String LOCK_TIMEOUT_MS = "3000";

    // Acquire FOR UPDATE row locks in deterministic ascending UUID order to prevent deadlocks
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @QueryHints(@QueryHint(name = "jakarta.persistence.lock.timeout", value = LOCK_TIMEOUT_MS))
    @Query("SELECT a FROM Account a WHERE a.id IN :ids ORDER BY a.id ASC")
    List<Account> findAllByIdInForUpdateOrderByIdAsc(@Param("ids") Collection<UUID> ids);

    // Acquire FOR UPDATE row lock for a single account with bounded wait timeout
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @QueryHints(@QueryHint(name = "jakarta.persistence.lock.timeout", value = LOCK_TIMEOUT_MS))
    @Query("SELECT a FROM Account a WHERE a.id = :id")
    Optional<Account> findByIdForUpdate(@Param("id") UUID id);
}

