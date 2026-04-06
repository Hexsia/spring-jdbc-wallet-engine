package dev.hexsia.springjdbcwalletengine.repository;

import dev.hexsia.springjdbcwalletengine.model.Users;
import org.springframework.jdbc.core.DataClassRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class UserRepository {
    private final JdbcTemplate jdbcTemplate;
    private final RowMapper<Users> rowMapper = new DataClassRowMapper<>(Users.class);

    public UserRepository(JdbcTemplate jdbcTemplate) { this.jdbcTemplate = jdbcTemplate; }

    // Write New User
    public void saveUser(Users user) {
        String sql = """
                INSERT INTO users (id, name, email, created_at)
                VALUES (?, ?, ?, ?)
                """;
        jdbcTemplate.update(sql, user.id(), user.name(), user.email(), user.createdAt());
    }

    // Find User
    public Optional<Users> findById(UUID id) {
        String sql = "SELECT * FROM users WHERE id = ? FOR UPDATE";
        return jdbcTemplate.query(sql, rowMapper, id).stream().findFirst();
    }

}
