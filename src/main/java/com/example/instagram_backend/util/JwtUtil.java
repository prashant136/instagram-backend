package com.example.instagram_backend.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtil {
    // secret key (keep long & random)
    private final String SECRET_KEY =
            "my_super_secret_key_which_should_be_very_long_123456";

    // 15 minutes
    private final long EXPIRATION_TIME = 15 * 60 * 1000;

    public String generateToken(String email) {

        return Jwts.builder()
                .setSubject(email) // who this token belongs to
                .setIssuedAt(new Date()) // token creation time
                .setExpiration(
                        new Date(System.currentTimeMillis() + EXPIRATION_TIME)
                )
                .signWith(
                        Keys.hmacShaKeyFor(SECRET_KEY.getBytes()),
                        SignatureAlgorithm.HS256
                )
                .compact();
    }

    public String getEmailFromToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY.getBytes())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

}
