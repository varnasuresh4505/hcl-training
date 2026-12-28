package com.example.student.service;

import org.springframework.stereotype.Service;

@Service
public class GradeCalculator {

    public String calculateGrade(int marks) {

        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException(
                    "Marks must be between 0 and 100"
            );
        }

        if (marks >= 75) {
            return "A";
        } else if (marks >= 50) {
            return "D";
        } else {
            return "F";
        }
    }
}
