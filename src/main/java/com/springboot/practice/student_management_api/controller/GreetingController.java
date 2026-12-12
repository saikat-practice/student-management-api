package com.springboot.practice.student_management_api.controller;

import org.springframework.web.bind.annotation.RestController;

import com.springboot.practice.student_management_api.service.GreetingService;

@RestController
public class GreetingController {
    private GreetingService greetingService;

    public GreetingController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }
    
    
}
