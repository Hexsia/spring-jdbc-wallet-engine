package dev.hexsia.springjdbcwalletengine.model;

import java.math.BigDecimal;
import java.util.UUID;

public record TransferRequest(
        UUID senderWalletId,
        UUID receiverWalletId,
        BigDecimal amount,
        String idempotencyKey,
        String notes
)
{ }
