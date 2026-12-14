package com.springboot.practice.student_management_api.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.practice.student_management_api.dto.CreateStudentRequestDto;
import com.springboot.practice.student_management_api.dto.StudentResponseDto;
import com.springboot.practice.student_management_api.dto.UpdateStudentRequestDto;
import com.springboot.practice.student_management_api.entity.Student;
import com.springboot.practice.student_management_api.service.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    
    StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<StudentResponseDto> create(@RequestBody CreateStudentRequestDto createStudentRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.saveStudent(createStudentRequestDto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id){
        Student student = studentService.getStudent(id);
        if(student==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(student);
    }

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudent(){
        return ResponseEntity.ok(studentService.getStudents());
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseDto> update(@PathVariable Long id, @RequestBody UpdateStudentRequestDto updateStudentRequestDto){
        StudentResponseDto studentResponseDto = studentService.updateStudent(id, updateStudentRequestDto);
        if(studentResponseDto==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(studentResponseDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id){
        Boolean isDeleted = studentService.deleteStudent(id);
        if(!isDeleted){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Deleted successfully");
    }
    
}
