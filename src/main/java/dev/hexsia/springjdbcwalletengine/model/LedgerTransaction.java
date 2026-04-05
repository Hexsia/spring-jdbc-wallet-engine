package dev.hexsia.springjdbcwalletengine.model;

import java.util.UUID;
import java.time.LocalDateTime;

public record LedgerTransaction(
        UUID id,
        String type,
        String status,
        String idempotencyKey,
        String notes,
        LocalDateTime createdAt
)
{ }
