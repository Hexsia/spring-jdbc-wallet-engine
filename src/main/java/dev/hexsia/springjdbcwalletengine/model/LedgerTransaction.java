package dev.hexsia.springjdbcwalletengine.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.util.UUID;
import java.time.LocalDateTime;

@Table("ledger_transactions")
public record LedgerTransaction(
        @Id UUID id,
        String type,
        String status,
        String idempotencyKey,
        String notes,
        LocalDateTime createdAt
)
{ }
