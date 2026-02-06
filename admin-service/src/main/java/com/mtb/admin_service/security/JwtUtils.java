package com.mtb.admin_service.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;

@Component
@Slf4j
public class JwtUtils {

    @Value("${jwt.secret}")
    private String jwtSecret;

    private SecretKey secretKey;

    @PostConstruct
    public void init() {
        log.info("Initializing JWT secret key for Admin Service");
        this.secretKey = Keys.hmacShaKeyFor(jwtSecret.getBytes());
    }

    /**
     * Validate token and return claims
     */
    public Claims validateAndGetClaims(String jwt) {

        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(jwt)
                .getPayload();
    }

    /**
     * Extract role from token
     */
    public String extractRole(String jwt) {
        Claims claims = validateAndGetClaims(jwt);
        return claims.get("user_role", String.class);
    }

    /**
     * Extract user id from token
     */
    public Long extractUserId(String jwt) {
        Claims claims = validateAndGetClaims(jwt);
        return Long.valueOf(claims.get("user_id", String.class));
    }
}
