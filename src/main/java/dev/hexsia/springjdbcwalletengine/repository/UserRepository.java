package dev.hexsia.springjdbcwalletengine.repository;

import dev.hexsia.springjdbcwalletengine.model.Users;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {
    private final JdbcTemplate jdbcTemplate;

    public UserRepository(JdbcTemplate jdbcTemplate) { this.jdbcTemplate = jdbcTemplate; }

    // Write New User
    public void saveUser(Users user) {
        String sql = """
                INSERT INTO users (id, name, email, created_at)
                VALUES (?, ?, ?, ?)
                """;
        jdbcTemplate.update(sql, user.id(), user.name(), user.email(), user.createdAt());
    }

}
