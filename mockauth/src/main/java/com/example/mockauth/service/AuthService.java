package com.example.mockauth.service;

import com.example.mockauth.dto.AuthRequest;
import com.example.mockauth.dto.SendOtpRequest;
import org.springframework.http.ResponseEntity;

public interface AuthService {

    // LOGIN
    ResponseEntity<Object> authenticate(AuthRequest request);

    // AUTHORIZE (JWT)
    ResponseEntity<Object> authorize(String authHeader);

    // SEND OTP
    ResponseEntity<Object> sendOtp(String apiKey, String authHeader, SendOtpRequest request);

}
