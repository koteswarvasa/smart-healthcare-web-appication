package com.hms.hospital_management_system.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hms.hospital_management_system.model.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    Optional<Patient> findByEmail(String email);
    
    Optional<Patient> findByUserId(Long userId);
    
    Optional<Patient> findByUserUsername(String username);
}
