package com.hms.hospital_management_system.controller;


import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.hms.hospital_management_system.model.Patient;
import com.hms.hospital_management_system.model.User;
import com.hms.hospital_management_system.repository.PatientRepository;
import com.hms.hospital_management_system.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class PatientDashboardController {

    private final UserRepository userRepository;
    private final PatientRepository patientRepository;

    @GetMapping("/patient/dashboard")
    public String dashboard(Authentication authentication, Model model) {

        String username = authentication.getName();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Patient patient = patientRepository.findByUserId(user.getId())
                .orElse(null);

        if (patient == null) {
            // 👉 If no patient → go to register page
            return "redirect:/patients/register";
        }

        model.addAttribute("patient", patient);

        return "patient-dashboard";
    }
    
    
}
