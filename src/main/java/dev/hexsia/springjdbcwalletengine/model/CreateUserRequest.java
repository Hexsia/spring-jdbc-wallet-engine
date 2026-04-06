package dev.hexsia.springjdbcwalletengine.model;

public record CreateUserRequest (
        String name,
        String email
)
{ }
