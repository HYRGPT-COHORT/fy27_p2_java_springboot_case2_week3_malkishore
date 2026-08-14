package com.deloitte.issuetracker.user.controller;

import com.deloitte.issuetracker.user.dto.LoginRequestDTO;
import com.deloitte.issuetracker.user.dto.UserRequestDTO;
import com.deloitte.issuetracker.user.dto.UserResponseDTO;
import com.deloitte.issuetracker.user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@Tag(name = "User Service", description = "APIs for user sign up, login and user management")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    @Operation(summary = "Sign up / create a new user")
    public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody UserRequestDTO requestDTO) {
        return new ResponseEntity<>(userService.createUser(requestDTO), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    @Operation(summary = "Authenticate a user and log them in")
    public ResponseEntity<UserResponseDTO> login(@Valid @RequestBody LoginRequestDTO loginRequestDTO) {
        return ResponseEntity.ok(userService.login(loginRequestDTO));
    }

    @GetMapping
    @Operation(summary = "Retrieve a list of all users")
    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{userId}")
    @Operation(summary = "Retrieve details of a specific user by user ID")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long userId) {
        return ResponseEntity.ok(userService.getUserById(userId));
    }

    @GetMapping("/{userId}/issues")
    @Operation(summary = "Retrieve issues assigned to a specific user by user ID (inter-service call)")
    public ResponseEntity<Object> getIssuesByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(userService.getIssuesByUserId(userId));
    }

    @GetMapping("/username/{username}/issues")
    @Operation(summary = "Retrieve issues assigned to a specific user by username (inter-service call)")
    public ResponseEntity<Object> getIssuesByUsername(@PathVariable String username) {
        return ResponseEntity.ok(userService.getIssuesByUsername(username));
    }
}
