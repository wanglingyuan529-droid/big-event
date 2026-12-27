package com.example.demo.utils;

import java.util.Base64;
import java.util.Date;
import java.util.UUID;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    private final SecretKey key;
    private final long expire;

    public JwtUtil(@Value("${app.jwt.secret}") String secret,
            @Value("${app.jwt.expire:7200000}") long expire) {
        this.key = Keys.hmacShaKeyFor(Base64.getDecoder().decode(secret));
        if (expire < 1000) {
            throw new IllegalArgumentException("app.jwt.expire 至少为 1000 毫秒");
        }
        this.expire = expire;
    }

    public String create(Long userId, String username) {
        long now = System.currentTimeMillis();
        return Jwts.builder()
                .id(UUID.randomUUID().toString())
                .subject(String.valueOf(userId))
                .claim("username", username)
                .issuedAt(new Date(now))
                .expiration(new Date(now + expire))
                .signWith(key)
                .compact();
    }

    public Claims parse(String token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
