package com.example.offdaytravel.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/countries/**").permitAll()
                        .requestMatchers("/api/holidays/**").permitAll()
                        .requestMatchers("/api/holidays/**").permitAll()
                        .requestMatchers("/api/workday/**").permitAll()
                        .anyRequest().permitAll()
                );

        return http.build();
    }
}