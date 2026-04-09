package com.hms.hospital_management_system.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.hms.hospital_management_system.model.Billing;
import com.hms.hospital_management_system.service.BillingService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/billing")
public class BillingController {

    private final BillingService billingService;

    // Generate Bill
    @GetMapping("/generate")
    public String generateBill(@RequestParam Long appointmentId,
                               @RequestParam double amount) {

        billingService.generateBill(appointmentId, amount);
        return "redirect:/billing/view?appointmentId=" + appointmentId;
    }

    // View Single Bill (by appointment)
    @GetMapping("/view")
    public String viewBill(@RequestParam Long appointmentId, Model model) {

        Billing bill = billingService.getBillByAppointment(appointmentId);
        model.addAttribute("bill", bill);

        return "bill-view";
    }

    // Pay Bill
    @GetMapping("/pay")
    public String payBill(@RequestParam Long billId) {

        billingService.markAsPaid(billId);
        return "redirect:/";
    }

    // View ALL bills of logged-in user
    @GetMapping("/my")
    public String myBills(Principal principal, Model model) {

        String username = principal.getName();

        List<Billing> bills = billingService.getBillsByUsername(username);

        model.addAttribute("bills", bills);

        return "billing-list"; // ✅ CORRECT
    }

}