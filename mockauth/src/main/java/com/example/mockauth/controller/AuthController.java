package com.example.mockauth.controller;

import com.example.mockauth.dto.AuthRequest;
import com.example.mockauth.dto.SendOtpRequest;
import com.example.mockauth.service.AuthService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/apg/auth")
public class AuthController {

    private static final Logger log = LoggerFactory.getLogger(AuthController.class);
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // ------------------- LOGIN -------------------
    @PostMapping("/login")
    public ResponseEntity<Object> login(
            @RequestHeader(value = "apikey", required = false) String apiKey,
            @RequestBody AuthRequest request) {

        log.info("🔹 Login request received → username={}", request.getUsername());
        return authService.authenticate(request);
    }


    // ------------------- AUTHORIZE -------------------
    @GetMapping("/authorize")
    public ResponseEntity<Object> authorize(
            @RequestHeader(value = "Authorization", required = false) String authHeader) {

        log.info("🔹 Authorization API triggered");
        return authService.authorize(authHeader);
    }


    @PostMapping("/sendotp")
    public ResponseEntity<Object> sendOtp(
            @RequestHeader(value = "x-api-key", required = false) String apiKey,
            @RequestHeader(value = "Authorization", required = false) String authHeader,
            @Valid @RequestBody SendOtpRequest request
    ) {
        return authService.sendOtp(apiKey, authHeader, request);
    }


}
