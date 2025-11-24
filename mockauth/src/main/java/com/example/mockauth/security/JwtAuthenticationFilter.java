package com.example.mockauth.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory; // ✅ Logging import
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private static final Logger logger = LoggerFactory.getLogger(JwtAuthenticationFilter.class);

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain chain)
            throws ServletException, IOException {

        String header = request.getHeader("Authorization");
        String requestURI = request.getRequestURI();

        logger.debug("🔹 Incoming request: [{}] {}", request.getMethod(), requestURI);

        try {
            if (header == null || !header.startsWith("Bearer ")) {
                logger.debug("⚠️ No valid Authorization header found for request: {}", requestURI);
                chain.doFilter(request, response);
                return;
            }

            // ✅ Extract token
            String token = header.substring(7);
            logger.debug("🧩 JWT extracted: {}", token);

            // ✅ Validate token
            if (JwtTokenUtil.validateToken(token)) {
                String username = JwtTokenUtil.extractUsername(token);
                String role = JwtTokenUtil.extractRole(token);
                logger.info("✅ Valid JWT for user: {}, role: {}", username, role);

                List<SimpleGrantedAuthority> authorities =
                        Collections.singletonList(new SimpleGrantedAuthority(role));

                // ✅ Set authentication context
                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(username, null, authorities);
                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                SecurityContextHolder.getContext().setAuthentication(authentication);
                logger.debug("🔐 Security context updated for user: {}", username);

            } else {
                logger.warn("🚫 Invalid JWT detected in request: {}", requestURI);
            }

        } catch (Exception e) {
            logger.error("💥 Error processing JWT in filter for request: {} - {}", requestURI, e.getMessage(), e);
        }

        chain.doFilter(request, response);
        logger.debug("➡️ Continuing filter chain for request: {}", requestURI);
    }
}
