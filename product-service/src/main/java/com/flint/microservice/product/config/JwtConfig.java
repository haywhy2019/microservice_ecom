package com.flint.microservice.product.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.jwt.JwtDecoder;

@Configuration
public class JwtConfig {
    @Value("${security.jwt.secret}")
    private String jwtSecret;

    @Bean
    public JwtDecoder jwtDecoder() {
        return org.springframework.security.oauth2.jwt.NimbusJwtDecoder.withSecretKey(
                new javax.crypto.spec.SecretKeySpec(
                        java.util.Base64.getDecoder().decode(jwtSecret),
                        "HmacSHA256"
                )
        ).build();
    }
}
