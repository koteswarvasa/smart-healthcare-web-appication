package com.hms.hospital_management_system.repository;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hms.hospital_management_system.model.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    List<Doctor> findBySpecialization(String specialization);
    
    Optional<Doctor> findByName(String name);
    
    Optional<Doctor> findByUserUsername(String username);
}


