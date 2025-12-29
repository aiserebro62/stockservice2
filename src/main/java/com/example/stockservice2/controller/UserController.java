package com.example.stockservice2.controller;

import com.example.stockservice2.dto.ApiResponse;
import com.example.stockservice2.dto.RegisterRequest;
import com.example.stockservice2.entity.User;
import com.example.stockservice2.repository.UserRepository;
import com.example.stockservice2.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor

public class UserController {

    private final UserService userService;
    private final UserRepository userRepository;

    @GetMapping
    public ResponseEntity<ApiResponse> getApiInfo() {
        return ResponseEntity.ok(new ApiResponse("User API is working!"));
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(@Valid @RequestBody RegisterRequest request) {
        userService.register(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ApiResponse("Пользователь успешно зарегистрирован"));
    }

    @GetMapping("/register-test")
    public ResponseEntity<ApiResponse> registerTest() {

        RegisterRequest testRequest = new RegisterRequest();
        testRequest.setName("Test User");
        testRequest.setEmail("test" + System.currentTimeMillis() + "@example.com");
        testRequest.setPassword("test123");

        userService.register(testRequest);
        return ResponseEntity.ok(new ApiResponse("Тестовый пользователь создан"));
    }

    @GetMapping("/test")
    public ResponseEntity<ApiResponse> test() {
        return ResponseEntity.ok(new ApiResponse("User endpoint works!"));
    }
    @GetMapping("/all")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userRepository.findAll();
        return ResponseEntity.ok(users);
    }

}