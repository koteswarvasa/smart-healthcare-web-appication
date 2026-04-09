package com.hms.hospital_management_system.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.hms.hospital_management_system.exception.ResourceNotFoundException;
import com.hms.hospital_management_system.model.Appointment;
import com.hms.hospital_management_system.model.Billing;
import com.hms.hospital_management_system.repository.AppointmentRepository;
import com.hms.hospital_management_system.repository.BillingRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BillingService {

    private final BillingRepository billingRepository;
    private final AppointmentRepository appointmentRepository;

    public Billing generateBill(Long appointmentId, double amount) {

        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found"));

        Billing billing = new Billing();
        billing.setAmount(amount);
        billing.setPaymentStatus("PENDING");
        billing.setAppointment(appointment);

        return billingRepository.save(billing);
    }

    public Billing getBillByAppointment(Long appointmentId) {
        return billingRepository.findByAppointmentId(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Bill not found"));
    }

    public Billing markAsPaid(Long billId) {
        Billing bill = billingRepository.findById(billId)
                .orElseThrow(() -> new ResourceNotFoundException("Bill not found"));

        bill.setPaymentStatus("PAID");
        return billingRepository.save(bill);
    }
    
    
    public List<Billing> getBillsByUsername(String username) {
        return billingRepository.findByAppointment_Patient_User_Username(username);
    }
}
