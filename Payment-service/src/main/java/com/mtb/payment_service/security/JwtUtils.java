package com.mtb.payment_service.security;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class JwtUtils {

    @Value("${jwt.secret}")
    private String jwtSecret;

    private SecretKey secretKey;

    @PostConstruct
    public void init() {
        log.info("Initializing JWT secret key for Booking Service");
        this.secretKey = Keys.hmacShaKeyFor(jwtSecret.getBytes());
    }

    /* ================= VALIDATE TOKEN ================= */

    public Claims validateAndGetClaims(String jwt) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(jwt)
                .getPayload();
    }

    /* ================= EXTRACT ROLE ================= */

    public String extractRole(String jwt) {
        return validateAndGetClaims(jwt)
                .get("user_role", String.class);
    }

    /* ================= EXTRACT USER ID ================= */

    public Long extractUserId(String jwt) {
        return Long.valueOf(
                validateAndGetClaims(jwt)
                        .get("user_id", String.class)
        );
    }
}
