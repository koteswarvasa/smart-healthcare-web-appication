package com.hms.hospital_management_system.config;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class CustomSuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication)
                                        throws IOException, ServletException {

        System.out.println("✅ LOGIN SUCCESS");

        for (GrantedAuthority auth : authentication.getAuthorities()) {

            String role = auth.getAuthority();
            System.out.println("ROLE: " + role);

            if (role.equals("ROLE_DOCTOR")) {
                response.sendRedirect("/doctor/dashboard");
                return; // 🔥 VERY IMPORTANT
            }

            if (role.equals("ROLE_PATIENT")) {
                response.sendRedirect("/patient/dashboard");
                return;
            }

            if (role.equals("ROLE_ADMIN")) {
                response.sendRedirect("/admin/dashboard");
                return;
            }
        }

        // fallback
        response.sendRedirect("/");
    }
}