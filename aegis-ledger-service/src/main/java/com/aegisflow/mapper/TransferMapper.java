package com.aegisflow.mapper;

import com.aegisflow.dto.TransferRequest;
import com.aegisflow.dto.TransferResponse;
import com.aegisflow.entity.Account;
import com.aegisflow.entity.LedgerEntry;
import com.aegisflow.entity.LedgerEntryType;
import com.aegisflow.entity.Transaction;
import com.aegisflow.entity.TransactionStatus;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;
import org.springframework.stereotype.Component;

/**
 * Pure mapper converting between transfer DTOs and {@link Transaction}/{@link LedgerEntry} entities.
 */
@Component
public class TransferMapper {

    private static final String INTERNAL_TRANSFER_CATEGORY = "INTERNAL_TRANSFER";

    /**
     * Maps a persisted {@link Transaction} to an immutable {@link TransferResponse}.
     *
     * @param transaction persisted transaction entity
     * @return immutable {@link TransferResponse}
     */
    public TransferResponse toTransferResponse(Transaction transaction) {
        if (transaction == null) {
            throw new IllegalArgumentException("transaction must not be null");
        }
        Account sourceAccount = transaction.getSourceAccount();
        Account destinationAccount = transaction.getDestinationAccount();
        UUID sourceAccountId = (sourceAccount != null) ? sourceAccount.getId() : null;
        UUID destinationAccountId = (destinationAccount != null) ? destinationAccount.getId() : null;

        // Derive currency from source account with destination fallback since transactions has no currency column in V1
        String currency = resolveCurrency(sourceAccount, destinationAccount);

        return new TransferResponse(
                transaction.getId(),
                transaction.getReferenceNumber(),
                transaction.getStatus(),
                sourceAccountId,
                destinationAccountId,
                transaction.getAmount(),
                currency,
                transaction.getCategory(),
                transaction.getNarration(),
                transaction.getCreatedAt()
        );
    }

    /**
     * Builds an unpersisted completed {@link Transaction} from a validated request and accounts.
     *
     * @param request            validated transfer request DTO
     * @param sourceAccount      source account entity
     * @param destinationAccount destination account entity
     * @param referenceNumber    generated UUIDv4 reference number
     * @return new {@link Transaction} entity
     */
    public Transaction toCompletedTransaction(
            TransferRequest request,
            Account sourceAccount,
            Account destinationAccount,
            String referenceNumber
    ) {
        if (request == null) {
            throw new IllegalArgumentException("request must not be null");
        }
        return Transaction.builder()
                .idempotencyKey(request.idempotencyKey())
                .referenceNumber(referenceNumber)
                .sourceAccount(sourceAccount)
                .destinationAccount(destinationAccount)
                .amount(new BigDecimal(request.amount()))
                .category(INTERNAL_TRANSFER_CATEGORY)
                .status(TransactionStatus.COMPLETED)
                .narration(request.narration())
                .build();
    }

    /**
     * Builds an immutable {@link LedgerEntry} row for either the DEBIT or CREDIT leg.
     *
     * @param transaction    parent transaction entity
     * @param account        affected account entity
     * @param entryType      DEBIT or CREDIT direction
     * @param amount         transfer amount
     * @param runningBalance post-transfer account balance
     * @return new {@link LedgerEntry} entity
     */
    public LedgerEntry toLedgerEntry(
            Transaction transaction,
            Account account,
            LedgerEntryType entryType,
            BigDecimal amount,
            BigDecimal runningBalance
    ) {
        return LedgerEntry.builder()
                .transaction(transaction)
                .account(account)
                .entryType(entryType)
                .amount(amount)
                .runningBalance(runningBalance)
                .entryDate(LocalDate.now())
                .build();
    }

    private String resolveCurrency(Account sourceAccount, Account destinationAccount) {
        if (sourceAccount != null) {
            return sourceAccount.getCurrency();
        }
        return (destinationAccount != null) ? destinationAccount.getCurrency() : null;
    }
}

