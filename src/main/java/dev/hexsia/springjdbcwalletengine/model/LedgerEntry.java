package dev.hexsia.springjdbcwalletengine.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.util.UUID;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Table("ledger_entries")
public record LedgerEntry(
        @Id UUID id,
        UUID transactionId,
        UUID walletId,
        BigDecimal amount,
        String type,
        LocalDateTime createdAt
)
{ }
