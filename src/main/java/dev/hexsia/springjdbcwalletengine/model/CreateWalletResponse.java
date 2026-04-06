package dev.hexsia.springjdbcwalletengine.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record CreateWalletResponse(
        UUID id,
        UUID userId,
        BigDecimal balance,
        String currency,
        LocalDateTime createdAt
)
{ }
