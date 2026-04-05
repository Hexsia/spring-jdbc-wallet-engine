package dev.hexsia.springjdbcwalletengine.repository;

import dev.hexsia.springjdbcwalletengine.model.LedgerTransaction;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class TransactionRepository {
    private final JdbcTemplate jdbcTemplate;

    public TransactionRepository(JdbcTemplate jdbcTemplate) { this.jdbcTemplate = jdbcTemplate; }

    public void saveTransaction(LedgerTransaction tx) {
        String sql = """
                INSERT INTO ledger_transactions (id, type, status, idempotency_key, notes, created_At)
                VALUES (?, ?, ?, ?, ?, ?)
                """;
        jdbcTemplate.update(sql, tx.id(), tx.type(), tx.status(), tx.idempotencyKey(), tx.notes(), tx.createdAt());
    }



}
