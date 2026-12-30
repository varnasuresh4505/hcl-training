package com.example.student.validation;

import com.example.student.model.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentValidator {

    public void validate(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student details are required");
        }
        if (student.getName() == null || student.getName().isBlank()) {
            throw new IllegalArgumentException("Student name is required");
        }
        if (student.getEmail() == null
                || !student.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException("A valid student email is required");
        }
        if (student.getMarks() == null
                || student.getMarks() < 0
                || student.getMarks() > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100");
        }
    }
}
