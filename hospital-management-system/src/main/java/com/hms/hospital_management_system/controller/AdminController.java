package com.hms.hospital_management_system.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.hms.hospital_management_system.model.Doctor;
import com.hms.hospital_management_system.service.AppointmentService;
import com.hms.hospital_management_system.service.DoctorService;
import com.hms.hospital_management_system.service.PatientService;
import com.hms.hospital_management_system.service.PrescriptionService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin")
public class AdminController {

    private final DoctorService doctorService;
    private final PatientService patientService;
    private final AppointmentService appointmentService;
    private final PrescriptionService prescriptionService;

    // ✅ ================= DASHBOARD =================
    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("doctorCount", doctorService.getAllDoctors().size());
        model.addAttribute("patientCount", patientService.getAllPatients().size());
        model.addAttribute("appointmentCount", appointmentService.getAllAppointments().size());

        return "admin-dashboard";
    }

    // ✅ ================= DOCTOR MANAGEMENT =================

    // View all doctors
    @GetMapping("/doctors")
    public String getDoctors(Model model) {
        model.addAttribute("doctors", doctorService.getAllDoctors());
        return "admin-doctors";
    }

    // Show add doctor form
    @GetMapping("/doctors/add")
    public String addDoctorForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "doctor-form";
    }

    // Save doctor
    @PostMapping("/doctors/save")
    public String saveDoctor(@ModelAttribute Doctor doctor) {
        doctorService.saveDoctor(doctor);
        return "redirect:/admin/doctors";
    }

    // Delete doctor
    @GetMapping("/doctors/delete")
    public String deleteDoctor(@RequestParam Long id) {
        doctorService.deleteDoctor(id);
        return "redirect:/admin/doctors";
    }

    // ✅ ================= PATIENT MANAGEMENT =================

    // View all patients
    @GetMapping("/patients")
    public String getPatients(Model model) {
        model.addAttribute("patients", patientService.getAllPatients());
        return "admin-patients";
    }

    // Optional: Delete patient
    @GetMapping("/patients/delete")
    public String deletePatient(@RequestParam Long id) {
        patientService.deletePatient(id);
        return "redirect:/admin/patients";
    }

    // ✅ ================= PRESCRIPTION MANAGEMENT =================

    // View all prescriptions
    @GetMapping("/prescriptions")
    public String getPrescriptions(Model model) {
        model.addAttribute("prescriptions", prescriptionService.getAll());
        return "admin-prescriptions";
    }

}
