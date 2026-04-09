package com.hms.hospital_management_system.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hms.hospital_management_system.exception.ResourceNotFoundException;
import com.hms.hospital_management_system.model.Appointment;
import com.hms.hospital_management_system.model.Doctor;
import com.hms.hospital_management_system.model.Patient;
import com.hms.hospital_management_system.repository.AppointmentRepository;
import com.hms.hospital_management_system.repository.DoctorRepository;
import com.hms.hospital_management_system.repository.PatientRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    // ✅ Book Appointment
    public Appointment bookAppointment(Long patientId, Long doctorId, Appointment appointment) {

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found"));

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setStatus("BOOKED");

        return appointmentRepository.save(appointment);
    }

    // ✅ Get appointments by patient
    public List<Appointment> getAppointmentsByPatient(Long patientId) {
        return appointmentRepository.findByPatientId(patientId);
    }

    // 🔥 ADD THIS (YOUR MISSING METHOD)
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    // 🔥 OPTIONAL (BEST PRACTICE)
    public List<Appointment> getAppointmentsByDoctor(Long doctorId) {
        return appointmentRepository.findByDoctorId(doctorId);
    }
    
    
}