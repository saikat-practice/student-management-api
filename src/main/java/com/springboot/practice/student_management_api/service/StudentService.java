package com.springboot.practice.student_management_api.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.springboot.practice.student_management_api.entity.Student;
import com.springboot.practice.student_management_api.repository.StudentRepository;

@Service
public class StudentService {

    StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student saveStudent(Student student){
        return studentRepository.save(student);
    }

    public Student getStudent(Long id){
        if (!studentRepository.existsById(id)) {
            return null;
        }
        return studentRepository.findById(id).get();
    }

    public List<Student> getStudents(){
        return studentRepository.findAll();
    }

    public Student updateStudent(Long id, Student student){
        if (!studentRepository.existsById(id)) {
            return null;
        }
        student.setId(id);
        return studentRepository.save(student);
    }

    public Boolean deleteStudent(Long id){
        if (!studentRepository.existsById(id)) {
            return false;
        }

        studentRepository.deleteById(id);
        return true;
    }
}
