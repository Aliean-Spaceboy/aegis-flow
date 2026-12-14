package com.aegisflow.helper;

import org.springframework.stereotype.Component;

/**
 * Stateless helper that masks raw bank account numbers before API exposure.
 */
@Component
public class AccountMaskingHelper {

    private static final String MASK_PREFIX = "****";
    private static final int VISIBLE_DIGITS = 4;

    /**
     * Masks leading characters of an account number, exposing at most the trailing four digits.
     *
     * @param accountNumber raw account number
     * @return masked account number (e.g. {@code ****7890})
     */
    public String maskAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.isBlank()) {
            return MASK_PREFIX;
        }
        String trimmed = accountNumber.trim();
        if (trimmed.length() <= VISIBLE_DIGITS) {
            return MASK_PREFIX + trimmed;
        }
        // Preserve only the last 4 digits behind the standard mask prefix
        return MASK_PREFIX + trimmed.substring(trimmed.length() - VISIBLE_DIGITS);
    }
}

