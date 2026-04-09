package com.hms.hospital_management_system.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.hms.hospital_management_system.model.Doctor;
import com.hms.hospital_management_system.repository.DoctorRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public Doctor saveDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public List<Doctor> getBySpecialization(String specialization) {
        return doctorRepository.findBySpecialization(specialization);
    }
    
    public Doctor getDoctorByUsername(String username) {
    	return doctorRepository.findByName(username).orElse(null);
    }

    // ✅ Delete doctor
    public void deleteDoctor(Long id) {
        doctorRepository.deleteById(id);
    }
    
    
}


