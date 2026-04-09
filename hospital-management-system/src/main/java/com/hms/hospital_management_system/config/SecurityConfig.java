package com.hms.hospital_management_system.config;

import lombok.RequiredArgsConstructor;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final CustomSuccessHandler successHandler;

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
        .authorizeHttpRequests(auth -> auth

        	    // ✅ PUBLIC
        	    .requestMatchers("/login", "/register", "/css/**", "/js/**").permitAll()

        	    // ✅ ADMIN
        	    .requestMatchers("/admin/**").hasRole("ADMIN")

        	    // ✅ DOCTOR ACCESS
        	    .requestMatchers("/doctor/**").hasRole("DOCTOR")
        	    .requestMatchers("/appointments/all").hasRole("DOCTOR") // 🔥 IMPORTANT
        	    .requestMatchers("/prescriptions/**").hasRole("DOCTOR") // 🔥 IMPORTANT

        	    // ✅ PATIENT ACCESS
        	    .requestMatchers("/patients/**").hasRole("PATIENT")
        	    .requestMatchers("/appointments/my").hasRole("PATIENT")
        	    .requestMatchers("/billing/**").hasRole("PATIENT")

        	    .anyRequest().authenticated()
        	)
            .formLogin(form -> form
            	    .loginPage("/login")
            	    .successHandler(successHandler)
            	    .failureUrl("/login?error") // ✅ ADD THIS (helps debug)
            	    .permitAll()
            	)
            .logout(logout -> logout
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            );

        return http.build();
    }
}