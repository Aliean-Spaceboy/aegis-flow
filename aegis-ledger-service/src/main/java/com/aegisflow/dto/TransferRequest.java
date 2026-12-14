package com.aegisflow.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.util.UUID;

/**
 * Immutable request DTO for {@code POST /api/v1/ledger/transfers}; currency is derived from accounts.
 */
public record TransferRequest(
        @NotNull(message = "sourceAccountId is required")
        UUID sourceAccountId,

        @NotNull(message = "destinationAccountId is required")
        UUID destinationAccountId,

        // Enforce strictly positive decimal string (> 0) with at most 2 decimal places and no silent rounding
        @NotBlank(message = "amount is required")
        @Pattern(
                regexp = AMOUNT_DECIMAL_REGEX,
                message = "amount must be a positive decimal string with at most 2 decimal places"
        )
        String amount,

        // Enforce strict UUIDv4 format within V1 transactions.idempotency_key VARCHAR(64) limit
        @NotBlank(message = "idempotencyKey is required")
        @Size(max = 64, message = "idempotencyKey must not exceed 64 characters")
        @Pattern(
                regexp = UUID_V4_REGEX,
                message = "idempotencyKey must be a valid UUIDv4"
        )
        String idempotencyKey,

        @Size(max = 500, message = "narration must not exceed 500 characters")
        String narration
) {

    public static final String AMOUNT_DECIMAL_REGEX =
            "^(?:[1-9]\\d{0,14}(?:\\.\\d{1,2})?|0\\.0?[1-9]|0\\.[1-9]\\d?)$";

    public static final String UUID_V4_REGEX =
            "^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-4[0-9a-fA-F]{3}-[89abAB][0-9a-fA-F]{3}-[0-9a-fA-F]{12}$";

    // Reject identical source and destination accounts when both UUIDs are present
    @JsonIgnore
    @AssertTrue(message = "sourceAccountId and destinationAccountId must be different")
    public boolean isDistinctAccounts() {
        return sourceAccountId == null || destinationAccountId == null || !sourceAccountId.equals(destinationAccountId);
    }
}

