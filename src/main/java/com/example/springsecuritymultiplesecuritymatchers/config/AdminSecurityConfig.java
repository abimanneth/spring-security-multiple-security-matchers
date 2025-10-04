package com.example.springsecuritymultiplesecuritymatchers.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@Order(3) // evaluated before the default chain
public class AdminSecurityConfig {

    @Bean(name = "adminSecurityFilterChain")
    public SecurityFilterChain adminSecurity(HttpSecurity http) throws Exception {
        http
                .securityMatcher("/api/v1/admin/**")         // applies only to /api/v1/admin/**
                .authorizeHttpRequests(auth -> auth.anyRequest().hasRole("ADMIN"))
                .formLogin(Customizer.withDefaults())         // simple for APIs
                .csrf(AbstractHttpConfigurer::disable);                // disable CSRF for API use
        return http.build();
    }
}
