package com.springboot.practice.student_management_api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.practice.student_management_api.service.GreetingService;


@RestController
@RequestMapping("api/hello")
public class GreetingController {
    private GreetingService greetingService;

    public GreetingController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<String> getGreeting(@PathVariable Long id, @RequestParam String name) {
        return ResponseEntity.ok("Hello, "+name+". Your id is "+id);
    }
    
    
}
