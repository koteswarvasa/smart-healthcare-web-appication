package com.hms.hospital_management_system.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.hms.hospital_management_system.exception.ResourceNotFoundException;
import com.hms.hospital_management_system.model.Prescription;
import com.hms.hospital_management_system.repository.PrescriptionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;

    public Prescription savePrescription(Prescription prescription) {
        return prescriptionRepository.save(prescription);
    }

    public Prescription getByAppointment(Long appointmentId) {
        return prescriptionRepository.findByAppointmentId(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Prescription not found"));
    }
    
    public List<Prescription> getAll() {
        return prescriptionRepository.findAll();
    }

}
