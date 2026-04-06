package dev.hexsia.springjdbcwalletengine.repository;

import dev.hexsia.springjdbcwalletengine.model.Wallet;

import org.springframework.jdbc.core.DataClassRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

@Repository
public class WalletRepository {
    private final JdbcTemplate jdbcTemplate;
    private final RowMapper<Wallet> rowMapper = new DataClassRowMapper<>(Wallet.class);

    public WalletRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Write new Wallet
    public void saveWallet( Wallet wallet ){
        String sql = """
                INSERT INTO wallets (id, user_id, balance, currency, version, created_at)
                VALUES (?, ?, ?, ?, ?, ?)
                """;
        jdbcTemplate.update(sql, wallet.id(), wallet.userId(), wallet.balance(), wallet.currency(), wallet.version(), wallet.createdAt());
    }


    // Read DB with lock
    public Optional<Wallet> findByIdWithLock(UUID id) {
        String sql = "SELECT * FROM wallets WHERE id = ? FOR UPDATE";
        return jdbcTemplate.query(sql, rowMapper, id).stream().findFirst();
    }

    // Read DB no lock
    public Optional<Wallet> findById(UUID id) {
        String sql = "SELECT * FROM wallets WHERE id = ?";
        return jdbcTemplate.query(sql, rowMapper, id).stream().findFirst();
    }

    // Update DB with version check
    public boolean updateBalance(UUID id, BigDecimal newBalance, int currentVersion) {
        String sql = """
                UPDATE wallets
                SET balance = ?, version = version + 1
                WHERE id = ? AND version = ?
                """;
        int rowsUpdated = jdbcTemplate.update(sql, newBalance, id, currentVersion);
        return rowsUpdated > 0;
    }

}
