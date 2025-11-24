package com.example.mockauth.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    // ✅ Logger instance to print security setup details during app startup
    private static final Logger log = LoggerFactory.getLogger(SecurityConfig.class);

    /**
     * ✅ Defines the SecurityFilterChain bean to configure Spring Security.
     * This method sets up the security rules for your application such as:
     * - Which endpoints are public or protected
     * - Disabling default security features for testing
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        // 🟢 Log when security configuration begins
        log.info("🔒 Initializing Security Configuration...");

        // 🔧 Configure HTTP security settings
        http
                // 🔸 Disable CSRF (Cross-Site Request Forgery) protection for local testing or Postman
                .csrf(csrf -> {
                    csrf.disable();
                    log.debug("✅ CSRF Protection: DISABLED (for Postman/local testing)");
                })

                // 🔸 Configure endpoint authorization rules
                .authorizeHttpRequests(auth -> {
                    // Allow access to login, authorization, and sendOtp APIs without authentication
                    auth.requestMatchers(
                            "/apg/auth/*"// ✅ Added: Allow sendOtp without authentication
                    ).permitAll();
                    log.info("✅ Public endpoints allowed: /apg/auth/login, /apg/auth/authorize, /apg/auth/sendOtp");

                    // Require authentication for all other endpoints
                    auth.anyRequest().authenticated();
                    log.info("🔐 All other endpoints require authentication");
                })

                // 🔸 Disable form-based login (we are using custom login APIs)
                .formLogin(login -> {
                    login.disable();
                    log.debug("✅ Form Login: DISABLED");
                })

                // 🔸 Disable HTTP Basic authentication (for cleaner API security)
                .httpBasic(basic -> {
                    basic.disable();
                    log.debug("✅ HTTP Basic Auth: DISABLED");
                });

        // 🟢 Log when configuration completes successfully
        log.info("✅ SecurityFilterChain successfully configured.");
        // Return the configured HttpSecurity object
        return http.build();
    }
}
