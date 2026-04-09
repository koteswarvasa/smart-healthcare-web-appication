package com.hms.hospital_management_system.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.hms.hospital_management_system.model.Prescription;
import com.hms.hospital_management_system.service.PrescriptionService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/prescriptions")
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("prescription", new Prescription());
        return "prescription-form";
    }

    @PostMapping("/save")
    public String savePrescription(@ModelAttribute Prescription prescription) {
        prescriptionService.savePrescription(prescription);
        return "redirect:/";
    }
}