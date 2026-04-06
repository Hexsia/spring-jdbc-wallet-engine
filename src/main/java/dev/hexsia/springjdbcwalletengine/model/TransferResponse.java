package dev.hexsia.springjdbcwalletengine.model;

public record TransferResponse(
        String status,
        String message,
        String idempotencyKey
)
{ }
