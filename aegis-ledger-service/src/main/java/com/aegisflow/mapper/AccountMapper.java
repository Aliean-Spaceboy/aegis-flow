package com.aegisflow.mapper;

import com.aegisflow.dto.AccountResponse;
import com.aegisflow.entity.Account;
import com.aegisflow.helper.AccountMaskingHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * Pure mapper converting {@link Account} entities into masked {@link AccountResponse} DTOs.
 */
@Component
@RequiredArgsConstructor
public class AccountMapper {

    private final AccountMaskingHelper accountMaskingHelper;

    /**
     * Maps a persisted {@link Account} entity to an immutable {@link AccountResponse}.
     *
     * @param account persisted account entity
     * @return masked {@link AccountResponse} without sensitive user or version fields
     */
    public AccountResponse toAccountResponse(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("account must not be null");
        }
        // Mask account number and omit User entity and internal optimistic version
        return new AccountResponse(
                account.getId(),
                accountMaskingHelper.maskAccountNumber(account.getAccountNumber()),
                account.getAccountType(),
                account.getCurrency(),
                account.getBalance(),
                account.getStatus(),
                account.getCreatedAt()
        );
    }
}

