package com.instapost.dailypost.config;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtil {

    @Value("${Secret.Key}")
    private String SECRET_KEY;

    private final long EXPIRATION_TIME=1000*60*60*24;

    public String generateToken(String username, String roleUser) {
        return Jwts.builder()
                .setSubject(username)
                .claim("role",roleUser)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+EXPIRATION_TIME))
                .signWith(SignatureAlgorithm.HS256,SECRET_KEY.getBytes())
                .compact();
    }
}
