package com.app.demo.services;

import java.time.Instant;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import com.app.demo.models.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtService {

    private final static String SECRET = "SECRET";


    public String generateToken(User user) {
        SecretKey key = Keys.hmacShaKeyFor(SECRET.getBytes());
        return Jwts
            .builder()
            .subject(user.getUsername())
            .claim("role", user.getRoles().name())
            .signWith(key)
            .issuedAt(Date.from(Instant.now()))
            .compact();
    }

    private boolean isTokenExpired(Claims claims) {
        return claims.getExpiration().before(new Date());
    }

    public String getTokenUsername(Claims claims) {
        return claims.getSubject();
    }

    private SecretKey getSecretKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }

    public Claims extractClaims(String token) {
        SecretKey key = getSecretKey();
        return Jwts.parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
    }

    public boolean validateToken(String token, String username) {
        Claims claims = extractClaims(token);
        try {
            String extractedUsername = getTokenUsername(claims);
            return (extractedUsername.equals(username) && !isTokenExpired(claims));
        } catch(Exception e) {
            System.out.println("Token is bad " +  e.getCause());
            return false;
        }
    }
}
