package com.hms.hospital_management_system.controller;


import java.security.Principal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/doctor")
public class DoctorDashboardController {


    // 👨‍⚕️ Doctor Dashboard
    @GetMapping("/dashboard")
    public String doctorDashboard(Model model, Principal principal) {

        String username = principal.getName();

        model.addAttribute("username", username); // just show username

        return "doctor-dashboard";
    }
}