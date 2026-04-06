package dev.hexsia.springjdbcwalletengine.service;

import dev.hexsia.springjdbcwalletengine.model.CreateUserRequest;
import dev.hexsia.springjdbcwalletengine.model.CreateUserResponse;
import dev.hexsia.springjdbcwalletengine.model.Users;
import dev.hexsia.springjdbcwalletengine.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public CreateUserResponse executeSave(CreateUserRequest userRequest) {

        UUID uid = UUID.randomUUID();
        Users newUser = new Users(uid, userRequest.name(), userRequest.email(), LocalDateTime.now());
        // Interact with Repository
        userRepository.saveUser(newUser);
        return new CreateUserResponse(newUser.id(), newUser.name(), newUser.email(), newUser.createdAt());
    }

}
