package com.example.stockservice2.controller;



import com.example.stockservice2.dto.ApiResponse;
import com.example.stockservice2.dto.RegisterRequest;
import com.example.stockservice2.service.UserService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor

public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(@Valid @RequestBody RegisterRequest request) {
        userService.register(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ApiResponse("Пользователь успешно зарегистрирован"));
    }

    @GetMapping("/register")
    public ResponseEntity<ApiResponse> registerInfo() {
        return ResponseEntity.ok(new ApiResponse("Для регистрации отправьте POST запрос на этот endpoint с данными пользователя"));
    }

    @GetMapping
    public ResponseEntity<String> getApiInfo() {
        return ResponseEntity.ok("User API is working!");
    }
}