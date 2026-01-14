// user-service/src/main/java/com/example/userservice/config/JwtConfig.java

package com.example.userservice.config;

import com.example.common.util.JwtUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JwtConfig {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private Long expiration;

    @Bean
    public JwtUtil jwtUtil() {
        JwtUtil jwtUtil = new JwtUtil();
        // 通过 setter 或反射注入属性（需要给 JwtUtil 加 setter）
        jwtUtil.setSecret(secret);
        jwtUtil.setExpiration(expiration);
        return jwtUtil;
    }
}