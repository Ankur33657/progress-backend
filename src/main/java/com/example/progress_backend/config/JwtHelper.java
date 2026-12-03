package com.example.progress_backend.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Service
public class JwtHelper {
    public final Key secretKey;

    @Value("${TokenExpire}")
    public Long AccessTokenExpire;



    public JwtHelper(@Value("${jwt_secret}") String secret) {
        byte[] keyBytes = secret.getBytes(StandardCharsets.UTF_8);
        this.secretKey = Keys.hmacShaKeyFor(keyBytes);
    }

    public String generateToken(String email, String role,Long currentUserId) {
        return Jwts.builder()
                .subject(email)
                .claim("email", email)
                .claim("role",role)
                .claim("id",currentUserId.toString())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + AccessTokenExpire))
                .signWith(secretKey)
                .compact();
    }

    public Claims getClaimsFromToken(String token) {
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        return Jwts.parser()
                .verifyWith((SecretKey) secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }



}
