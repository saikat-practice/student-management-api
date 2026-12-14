package com.springboot.practice.student_management_api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.springboot.practice.student_management_api.dto.CreateStudentRequestDto;
import com.springboot.practice.student_management_api.dto.StudentResponseDto;
import com.springboot.practice.student_management_api.dto.UpdateStudentRequestDto;
import com.springboot.practice.student_management_api.entity.Student;
import com.springboot.practice.student_management_api.repository.StudentRepository;

@Service
public class StudentService {

    StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public StudentResponseDto saveStudent(CreateStudentRequestDto createStudentRequestDto){
        Student student = createDtoMapToEntity(createStudentRequestDto);
        StudentResponseDto createStudentResponseDto = mapToResponseDto(studentRepository.save(student), "Student created successfully");
        return createStudentResponseDto;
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

    public StudentResponseDto updateStudent(Long id, UpdateStudentRequestDto updateStudentRequestDto){
        Optional<Student> existingStudent = studentRepository.findById(id);
        if(!existingStudent.isPresent()){
            return null;
        } 

        Student studentRequest = updateDtoMapToEntity(updateStudentRequestDto, id, existingStudent.get().getEmail());
        Student savedStudent = studentRepository.save(studentRequest); 
        return mapToResponseDto(savedStudent, "Student udpated successfully");
    }

    public Boolean deleteStudent(Long id){
        if (!studentRepository.existsById(id)) {
            return false;
        }

        studentRepository.deleteById(id);
        return true;
    }

    
    private StudentResponseDto mapToResponseDto(Student student, String message) {
        StudentResponseDto studentResponseDto = new StudentResponseDto();
        studentResponseDto.setId(student.getId());
        studentResponseDto.setName(student.getName());
        studentResponseDto.setEmail(student.getEmail());
        studentResponseDto.setCourse(student.getCourse());
        studentResponseDto.setMessage(message);

        return studentResponseDto;
    }

    private Student createDtoMapToEntity(CreateStudentRequestDto createStudentRequestDto) {
        Student student=new Student();
        student.setName(createStudentRequestDto.getName());
        student.setEmail(createStudentRequestDto.getEmail());
        student.setCourse(createStudentRequestDto.getCourse());

        return student;
    }

    private Student updateDtoMapToEntity(UpdateStudentRequestDto updateStudentRequestDto, Long id, String email) {
        Student student=new Student();
        student.setId(id);
        student.setName(updateStudentRequestDto.getName());
        student.setEmail(email);
        student.setCourse(updateStudentRequestDto.getCourse());

        return student;
    }
}
