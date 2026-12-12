package com.springboot.practice.student_management_api.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.springboot.practice.student_management_api.properties.StudentProperties;

@Service
public class GreetingService {

    // Not working here as on time of constructor, name is null 
    // and dependencies are loaded after constructor call 
    // @Value("${student.name}")
    // private String name;

    private StudentProperties studentProperties;

    // trying contructor output as controller endpoints are not defined yet
    public GreetingService(@Value("${student.subject}") String subject, StudentProperties studentProperties) {
        System.out.println("Student subject: "+subject);
        System.err.println("Student id: "+studentProperties.getId());
        System.err.println("Student name: "+studentProperties.getName());
        System.err.println("Student email: "+studentProperties.getEmail());
        System.err.println("Student roll: "+studentProperties.getRollNo());
        
    }

}
