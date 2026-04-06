package dev.hexsia.springjdbcwalletengine.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.relational.core.mapping.Table;

import java.util.UUID;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Table("wallets")
public record Wallet(
        @Id UUID id,
        UUID userId,
        BigDecimal balance,
        String currency,
        @Version Integer version,
        LocalDateTime createdAt
) { }
