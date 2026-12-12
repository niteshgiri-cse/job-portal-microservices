package com.nitesh.job.controller;

import com.nitesh.job.domain.UserRole;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @GetMapping
    public String home(){
        return "Service for managing company profile, and documents "+UserRole.ROLE_EMPLOYER;
    }
}
