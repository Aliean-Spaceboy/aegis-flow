package com.aegisflow.entity;

/**
 * Transaction lifecycle statuses permitted by the V1 {@code transactions} CHECK constraint.
 */
public enum TransactionStatus {
    INITIATED,
    COMPLETED,
    FAILED,
    REVERSED
}

