package dev.hexsia.springjdbcwalletengine.model;

import java.util.UUID;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record LedgerEntry(
        UUID id,
        UUID transactionId,
        UUID walletId,
        BigDecimal amount,
        String type,
        LocalDateTime createdAt
)
{ }
