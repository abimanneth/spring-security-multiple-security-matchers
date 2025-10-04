package com.example.springsecuritymultiplesecuritymatchers.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@Order(4) // evaluated before the default chain
public class UserSecurityConfig {

    @Bean(name = "userSecurityFilterChain")
    public SecurityFilterChain userSecurity(HttpSecurity http) throws Exception {
        http
                .securityMatcher("/api/v1/user/**")         // applies only to /api/v1/admin/**
                .authorizeHttpRequests(auth -> auth.anyRequest().hasRole("USER"))
                .formLogin(Customizer.withDefaults())         // simple for APIs
                .csrf(AbstractHttpConfigurer::disable);                // disable CSRF for API use
        return http.build();
    }
    @Bean(name = "defaultSecurityFilterChain")
    public SecurityFilterChain defaultSecurity(HttpSecurity http) throws Exception {
        http
                .securityMatcher("/**")
                .authorizeHttpRequests(auth -> auth
                        // add more public endpoints if needed:
                        .requestMatchers("/login").permitAll()
                        .requestMatchers("/actuator/health").permitAll()
                        .anyRequest().authenticated()
                )
                .formLogin(Customizer.withDefaults())
                .csrf(AbstractHttpConfigurer::disable);
        return http.build();
    }
}
