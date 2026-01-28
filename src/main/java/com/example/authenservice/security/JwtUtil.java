package com.example.authenservice.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.List;

@Component
public class JwtUtil {
    private final SecretKey secretKey;

    public JwtUtil(@Value("${secret}") String secret){
        this.secretKey=Keys.hmacShaKeyFor(secret.getBytes());
    }

    //claim extraction
    public String extractUserId(String token){
        return parseClaims(token).getSubject();
    }

    public List<String> extractRoles(String token){
        return parseClaims(token).get("roles", List.class);
    }

    Long validityInMS=1800000L;//1 hr
    //token generation
    public String generateToken(String userId, List<String> roles){
        return Jwts.builder()
                .subject(userId)
                .claim("roles", roles)
                .expiration(new Date(System.currentTimeMillis()+validityInMS))
                .signWith(secretKey)
                .issuedAt(new Date())
                .compact();
    }

    //token validation
    public boolean isValidToken(String token){
        try{
            parseClaims(token);
            return true;
        }catch (JwtException | IllegalArgumentException e){
            return false;
        }
    }

    //internal
    private Claims parseClaims(String token){
        return Jwts.parser().verifyWith(secretKey).build().parseSignedClaims(token).getPayload();
    }
}

