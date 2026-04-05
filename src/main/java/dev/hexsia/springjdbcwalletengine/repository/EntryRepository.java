package dev.hexsia.springjdbcwalletengine.repository;

import dev.hexsia.springjdbcwalletengine.model.LedgerEntry;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EntryRepository {
    private final JdbcTemplate jdbcTemplate;

    public EntryRepository(JdbcTemplate jdbcTemplate) { this.jdbcTemplate = jdbcTemplate; }

    public void saveEntry(List<LedgerEntry> entries) {
        String sql = """
                INSERT INTO ledger_entries (id, transaction_id, wallet_id, amount, type, created_at)
                VALUES (?, ?, ?, ?, ?, ?)
                """;
        jdbcTemplate.batchUpdate(sql, entries, entries.size(), (ps, entry) -> {
            ps.setObject(1, entry.id());
            ps.setObject(2, entry.transactionId());
            ps.setObject(3, entry.walletId());
            ps.setObject(4, entry.amount());
            ps.setObject(5, entry.type());
            ps.setObject(6, entry.createdAt());
        });
    }
}
