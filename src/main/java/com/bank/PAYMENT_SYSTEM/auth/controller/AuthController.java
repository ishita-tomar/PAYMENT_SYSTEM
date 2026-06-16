package com.bank.PAYMENT_SYSTEM.auth.controller;

import com.bank.PAYMENT_SYSTEM.auth.dto.AuthResponse;
import com.bank.PAYMENT_SYSTEM.auth.dto.LoginRequest;
import com.bank.PAYMENT_SYSTEM.auth.dto.RegisterRequest;
import com.bank.PAYMENT_SYSTEM.auth.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}