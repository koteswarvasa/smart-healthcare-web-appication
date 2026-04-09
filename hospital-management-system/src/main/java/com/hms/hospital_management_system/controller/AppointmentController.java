package com.hms.hospital_management_system.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.hms.hospital_management_system.model.Appointment;
import com.hms.hospital_management_system.model.Patient;
import com.hms.hospital_management_system.service.AppointmentService;
import com.hms.hospital_management_system.service.DoctorService;
import com.hms.hospital_management_system.service.PatientService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;
    private final PatientService patientService;
    private final DoctorService doctorService;

    // ✅ Show booking form
    @GetMapping("/book")
    public String showBookingForm(Model model) {
        model.addAttribute("appointment", new Appointment());
        model.addAttribute("patients", patientService.getAllPatients());
        model.addAttribute("doctors", doctorService.getAllDoctors());
        return "appointment-form";
    }

    // ✅ Save appointment
    @PostMapping("/save")
    public String bookAppointment(@RequestParam Long patientId,
                                 @RequestParam Long doctorId,
                                 @ModelAttribute Appointment appointment) {

        appointmentService.bookAppointment(patientId, doctorId, appointment);
        return "redirect:/appointments/my";
    }

    // ❌ OPTIONAL (can remove this)
    @GetMapping("/list")
    public String viewAppointments(@RequestParam Long patientId, Model model) {
        model.addAttribute("appointments",
                appointmentService.getAppointmentsByPatient(patientId));
        return "appointment-list";
    }

    // ✅ Patient view
    @GetMapping("/my")
    public String myAppointments(org.springframework.security.core.Authentication authentication,
                                Model model) {

        String username = authentication.getName();

        Patient patient = patientService.getPatientByUsername(username);

        if (patient == null) {
            return "redirect:/patients/register";
        }

        model.addAttribute("appointments",
                appointmentService.getAppointmentsByPatient(patient.getId()));

        return "my-appointments";
    }

    // ✅ Doctor/Admin view
    @GetMapping("/all")
    public String getAllAppointments(Model model) {
        model.addAttribute("appointments", appointmentService.getAllAppointments());
        return "doctor-appointment-list";
    }
}