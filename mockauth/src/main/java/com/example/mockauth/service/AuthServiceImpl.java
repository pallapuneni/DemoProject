package com.example.mockauth.service;

import com.example.mockauth.constants.AuthConstants;
import com.example.mockauth.dto.AuthRequest;
import com.example.mockauth.dto.SendOtpRequest;
import com.example.mockauth.security.JwtTokenUtil;
import com.example.mockauth.util.JsonReader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


import java.util.*;

@Service
public class AuthServiceImpl implements AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthServiceImpl.class);

    // =========================================================
    // 1️⃣ LOGIN → Generate Token
    // =========================================================
    @Override
    public ResponseEntity<Object> authenticate(AuthRequest request) {

        String username = request.getUsername();
        String password = request.getPassword();

        if (AuthConstants.VALID_USERS.containsKey(username)
                && AuthConstants.VALID_USERS.get(username).equals(password)) {

            String role = username.equalsIgnoreCase("admin") ? "ADMIN" : "USER";
            String token = JwtTokenUtil.generateToken(username, role);

            return ResponseEntity.ok(Map.of(
                    "message", AuthConstants.LOGIN_SUCCESS,
                    "token", token,
                    "token_type", "Bearer",
                    "user", username
            ));
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("message", AuthConstants.LOGIN_FAILURE));
    }

    // =========================================================
    // 2️⃣ AUTHORIZE → Validate JWT Token
    // =========================================================
    @Override
    public ResponseEntity<Object> authorize(String authHeader) {

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", AuthConstants.TOKEN_MISSING));
        }

        String token = authHeader.substring(7);

        if (!JwtTokenUtil.validateToken(token)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", AuthConstants.INVALID_TOKEN));
        }

        String user = JwtTokenUtil.extractUsername(token);
        String role = JwtTokenUtil.extractRole(token);

        return ResponseEntity.ok(Map.of(
                "message", AuthConstants.AUTH_SUCCESS,
                "user", user,
                "role", role
        ));
    }

    // =========================================================
    // 3️⃣ SEND OTP → Require API KEY + Valid JWT
    // =========================================================
    @Override
    public ResponseEntity<Object> sendOtp(String apiKey, String authHeader, SendOtpRequest request) {

        log.info("🔐 Validating API key and token...");

        // 1️⃣ Validate API KEY
        if (apiKey == null || !AuthConstants.VALID_API_KEY.equals(apiKey)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of(
                            "status", Map.of(
                                    "message", List.of(
                                            Map.of(
                                                    "messageDesc", "Invalid or missing API Key."
                                            )
                                    )
                            )
                    ));
        }

        // 2️⃣ Validate Authorization Header
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of(
                            "status", Map.of(
                                    "message", List.of(
                                            Map.of(
                                                    "messageDesc", "Missing or invalid Authorization token."
                                            )
                                    )
                            )
                    ));
        }

        // 3️⃣ Extract token from Authorization header
        String token = authHeader.substring(7);
        log.info("🔑 Extracted Token: {}", token);

        // 4️⃣ Validate Bank ID
        if (!AuthConstants.VALID_BANK_ID.equalsIgnoreCase(request.getBankId())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of(
                            "status", Map.of(
                                    "message", List.of(
                                            Map.of(
                                                    "messageDesc", "Invalid bankId."
                                            )
                                    )
                            )
                    ));
        }

        // 5️⃣ Generate OTP
        String otp = String.valueOf(new Random().nextInt(900000) + 100000);
        log.info("✅ OTP generated: {}", otp);

        return ResponseEntity.ok(
                Map.of(
                        "status", Map.of(
                                "message", List.of(
                                        Map.of(
                                                "messageDesc", "OTP generated successfully"
                                        )
                                )
                        ),
                        "otp", otp
                )
        );
    }
}