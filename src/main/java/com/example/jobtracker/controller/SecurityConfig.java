// package com.example.jobtracker.controller;

// import org.springframework.context.annotation.Bean; 
// import org.springframework.context.annotation.Configuration; 
// import org.springframework.security.config.annotation.web.builders.HttpSecurity; 
// import org.springframework.security.web.SecurityFilterChain;

// @Configuration 
// public class SecurityConfig { 
//     @Bean 
//     public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception { 
//         http .csrf(csrf -> csrf.disable()) // disable CSRF for simplicity 
//         .authorizeHttpRequests(auth -> auth 
//             .requestMatchers("/health").permitAll() // allow health endpoint 
//             .anyRequest().authenticated() // everything else requires auth 
//             )
//         .httpBasic(httpBasic -> {}); // basic auth for other endpoints
//         return http.build();
//  } }