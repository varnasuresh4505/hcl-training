package com.example.student.service;

import com.example.student.dto.*;
import com.example.student.entity.Student;
import com.example.student.exception.ResourceNotFoundException;
import com.example.student.repository.StudentRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    // Add student
    public StudentResponse addStudent(StudentRequest request) {

        Student student = new Student();

        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setCourse(request.getCourse());

        Student saved = repository.save(student);

        return convertToResponse(saved);
    }

    // Get all students
    public List<StudentResponse> getAllStudents() {

        return repository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Get student by ID
    public StudentResponse getStudentById(Long id) {

        Student student = findStudent(id);

        return convertToResponse(student);
    }

    // Update complete student details
    public StudentResponse updateStudent(
            Long id, StudentRequest request) {

        Student student = findStudent(id);

        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setCourse(request.getCourse());

        Student updated = repository.save(student);

        return convertToResponse(updated);
    }

    // Update selected student details
    public StudentResponse patchStudent(
            Long id, StudentPatchRequest request) {

        Student student = findStudent(id);

        if (request.getName() != null) {
            student.setName(request.getName());
        }

        if (request.getEmail() != null) {
            student.setEmail(request.getEmail());
        }

        if (request.getCourse() != null) {
            student.setCourse(request.getCourse());
        }

        Student updated = repository.save(student);

        return convertToResponse(updated);
    }

    // Delete student
    public void deleteStudent(Long id) {

        Student student = findStudent(id);

        repository.delete(student);
    }

    // Find student
    private Student findStudent(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Student not found with ID: " + id
                        )
                );
    }

    // Convert Entity to DTO
    private StudentResponse convertToResponse(Student student) {

        return new StudentResponse(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getCourse()
        );
    }
}
