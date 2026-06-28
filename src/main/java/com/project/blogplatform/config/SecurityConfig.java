package com.project.blogplatform.config;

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
                .requestMatchers(
                    "/api/users/**",
                    "/api/posts/**",
                    "/api/comments/**",
                    "/*.html",
                    "/",
                    "/static/**",
                    "/css/**",
                    "/js/**"
                ).permitAll()
                .anyRequest().permitAll()
            );

        return http.build();
    }
}