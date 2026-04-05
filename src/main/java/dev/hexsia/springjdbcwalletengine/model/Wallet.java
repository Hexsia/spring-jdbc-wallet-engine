package dev.hexsia.springjdbcwalletengine.model;

import java.util.UUID;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Wallet(
        UUID id,
        UUID userId,
        BigDecimal balance,
        String currency,
        Integer version,
        LocalDateTime createdAt
) { }
