package com.hms.hospital_management_system.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.hms.hospital_management_system.exception.ResourceNotFoundException;
import com.hms.hospital_management_system.model.Patient;
import com.hms.hospital_management_system.repository.PatientRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    public Patient savePatient(Patient patient) {
        return patientRepository.save(patient);
    }

    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    public Patient getPatientById(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));
    }
    
    public Patient getPatientByUsername(String username) {
        return patientRepository.findByUserUsername(username)
                .orElse(null);
    }
    

    public void deletePatient(Long id) {
        patientRepository.deleteById(id);
    }
    
    
}