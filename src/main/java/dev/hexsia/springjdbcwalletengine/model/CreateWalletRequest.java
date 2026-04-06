package dev.hexsia.springjdbcwalletengine.model;

import java.util.UUID;

public record CreateWalletRequest(
        UUID userId,
        String currency
)
{ }
