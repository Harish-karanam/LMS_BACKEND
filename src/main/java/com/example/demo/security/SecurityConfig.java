package com.example.demo.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .cors(cors -> {})
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth

                        .requestMatchers(
                                "/api/auth/**",
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/v3/api-docs/**"
                        ).permitAll()

                        .requestMatchers("/api/admin/**")
                        .hasRole("ADMIN")

                        .requestMatchers("/api/users", "/api/users/**")
                        .hasAnyAuthority("ROLE_ADMIN", "ROLE_HR", "ROLE_MANAGER")

                        .requestMatchers("/api/projects", "/api/projects/**")
                        .hasAnyAuthority("ROLE_ADMIN", "ROLE_HR", "ROLE_MANAGER")

                        .requestMatchers("/api/departments", "/api/departments/**")
                        .hasAnyAuthority("ROLE_ADMIN", "ROLE_HR", "ROLE_MANAGER")

                        .requestMatchers("/api/roles", "/api/roles/**")
                        .hasAnyAuthority("ROLE_ADMIN", "ROLE_HR")

                        .requestMatchers("/api/leave-types", "/api/leave-types/**")
                        .hasAnyAuthority("ROLE_ADMIN", "ROLE_HR")

                        .requestMatchers("/api/leave-balances", "/api/leave-balances/**")
                        .hasAnyAuthority("ROLE_ADMIN", "ROLE_HR", "ROLE_MANAGER", "ROLE_EMPLOYEE")

                        .requestMatchers("/api/leaves", "/api/leaves/**")
                        .hasAnyAuthority("ROLE_ADMIN", "ROLE_HR", "ROLE_MANAGER", "ROLE_EMPLOYEE")

                        .requestMatchers("/api/notifications", "/api/notifications/**")
                        .hasAnyAuthority("ROLE_ADMIN", "ROLE_HR", "ROLE_MANAGER", "ROLE_EMPLOYEE")

                        .requestMatchers("/api/audit-logs", "/api/audit-logs/**")
                        .hasAnyAuthority("ROLE_ADMIN", "ROLE_HR")

                        .requestMatchers("/api/hr/**")
                        .hasAuthority("ROLE_HR")

                        .anyRequest()
                        .authenticated()
                )

                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                .addFilterBefore(
                        jwtAuthFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config
    ) throws Exception {

        return config.getAuthenticationManager();
    }
}