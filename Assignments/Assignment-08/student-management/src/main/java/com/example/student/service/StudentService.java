
package com.example.student.service;

import com.example.student.model.Student;
import com.example.student.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final GradeCalculator gradeCalculator;

    public StudentService(
            StudentRepository studentRepository,
            GradeCalculator gradeCalculator) {

        this.studentRepository = studentRepository;
        this.gradeCalculator = gradeCalculator;
    }

    public Student addStudent(Student student) {

        gradeCalculator.calculateGrade(student.getMarks());

        return studentRepository.save(student);
    }

    public Student getStudentById(Long id) {

        return studentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Student not found with ID: " + id)
                );
    }

    public List<Student> getAllStudents() {

        return studentRepository.findAll();
    }

    public String getStudentGrade(Long id) {

        Student student = getStudentById(id);

        return gradeCalculator.calculateGrade(student.getMarks());
    }
}
