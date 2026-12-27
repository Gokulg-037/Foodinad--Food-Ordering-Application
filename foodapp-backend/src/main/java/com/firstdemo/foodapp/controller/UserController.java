package com.firstdemo.foodapp.controller;

import com.firstdemo.foodapp.entity.User;
import com.firstdemo.foodapp.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.firstdemo.foodapp.dto.RegisterRequestDTO;
import com.firstdemo.foodapp.dto.UserResponseDTO;
import jakarta.validation.Valid;
import com.firstdemo.foodapp.dto.LoginRequestDTO;
import com.firstdemo.foodapp.dto.LoginResponseDTO;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> registerUser(
            @Valid @RequestBody RegisterRequestDTO request) {

        return ResponseEntity.ok(userService.registerUser(request));
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> loginUser(
            @RequestBody LoginRequestDTO request) {

        return ResponseEntity.ok(userService.loginUser(request));
    }
}