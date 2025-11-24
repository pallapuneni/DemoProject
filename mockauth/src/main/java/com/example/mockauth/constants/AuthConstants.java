package com.example.mockauth.constants;

import java.util.Map;

public class AuthConstants {

    public static final String LOGIN_SUCCESS = "Login successful.";
    public static final String LOGIN_FAILURE = "Invalid username or password.";

    public static final String AUTH_SUCCESS = "Authorization successful.";
    public static final String INVALID_TOKEN = "Invalid or expired token.";
    public static final String TOKEN_MISSING = "Authorization token is missing.";

    public static final String VALID_API_KEY = "12e2435";
    public static final String VALID_BANK_ID = "abc1";

    public static final Map<String, String> VALID_USERS = Map.of(
            "testuser", "Password@123",
            "admin", "Admin@123",
            "mahankal","Mahankal@123"
    );

}
