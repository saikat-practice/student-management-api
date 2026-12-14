package com.springboot.practice.student_management_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.practice.student_management_api.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long>{
    
}
