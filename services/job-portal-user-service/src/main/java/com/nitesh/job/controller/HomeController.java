package com.nitesh.job.controller;

import com.nitesh.job.domain.UserRole;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @GetMapping
    public String getUser(){
        return "yes this is working properly"+ UserRole.ROLE_JOB_SEEKER;
    }
}
