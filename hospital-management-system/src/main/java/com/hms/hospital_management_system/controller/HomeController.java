package com.hms.hospital_management_system.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "index"; // home page
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
