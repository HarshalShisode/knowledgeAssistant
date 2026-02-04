package com.instapost.dailypost.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;

import javax.crypto.spec.SecretKeySpec;

@Configuration
public class JwtConfig {
    @Value("${Secret.Key}")
    private String SECRET_KEY;

    @Bean
    public JwtDecoder jwtDecoder(){
        SecretKeySpec keySpec=new SecretKeySpec(SECRET_KEY.getBytes(),"HmacSHA256");
        return NimbusJwtDecoder.withSecretKey(keySpec).build();
    }
}
