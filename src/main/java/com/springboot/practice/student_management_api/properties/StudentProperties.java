package com.springboot.practice.student_management_api.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties("student-prop")
public class StudentProperties {

    Long id;
    String name;
    String email;
    Long rollNo;
    
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public Long getRollNo() {
        return rollNo;
    }
    public void setRollNo(Long rollNo) {
        this.rollNo = rollNo;
    }

    
}
