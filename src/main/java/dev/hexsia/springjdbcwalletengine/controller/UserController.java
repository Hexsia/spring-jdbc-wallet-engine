package dev.hexsia.springjdbcwalletengine.controller;

import dev.hexsia.springjdbcwalletengine.model.CreateUserRequest;
import dev.hexsia.springjdbcwalletengine.model.CreateUserResponse;
import dev.hexsia.springjdbcwalletengine.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) { this.userService = userService; }

    @PostMapping
    public ResponseEntity<CreateUserResponse> createNewUser(@RequestBody CreateUserRequest userRequest) {
        // Hand request to service
        CreateUserResponse response = userService.executeSave(userRequest);
        //Success response
        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }
}
