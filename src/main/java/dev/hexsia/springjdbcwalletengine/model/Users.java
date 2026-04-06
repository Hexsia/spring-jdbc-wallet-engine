package dev.hexsia.springjdbcwalletengine.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;
import java.util.UUID;

@Table("users")
public record Users(
        @Id UUID id,
        String name,
        String email,
        LocalDateTime createdAt
)
{ }
