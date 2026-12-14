package com.aegisflow.dto;

import com.aegisflow.entity.TransactionStatus;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;


@JsonInclude(JsonInclude.Include.NON_NULL)
public record TransferResponse(
        UUID transactionId,
        String referenceNumber,
        TransactionStatus status,
        UUID sourceAccountId,
        UUID destinationAccountId,
        BigDecimal amount,
        String currency,
        String category,
        String narration,
        OffsetDateTime createdAt
) {
}

