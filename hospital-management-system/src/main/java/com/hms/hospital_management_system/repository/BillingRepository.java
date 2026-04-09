package com.hms.hospital_management_system.repository;



import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hms.hospital_management_system.model.Billing;

public interface BillingRepository extends JpaRepository<Billing, Long> {

    // 💰 Get billing by appointment
    Optional<Billing> findByAppointmentId(Long appointmentId);
    
    List<Billing> findByAppointment_Patient_User_Username(String username);
}
