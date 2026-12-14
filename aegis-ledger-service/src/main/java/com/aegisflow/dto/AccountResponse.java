package com.aegisflow.dto;

import com.aegisflow.entity.AccountStatus;
import com.aegisflow.entity.AccountType;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * Immutable response DTO exposing masked account details without sensitive user or version fields.
 */
public record AccountResponse(
        UUID id,
        String accountNumber,
        AccountType accountType,
        String currency,
        BigDecimal balance,
        AccountStatus status,
        OffsetDateTime createdAt
) {
}

