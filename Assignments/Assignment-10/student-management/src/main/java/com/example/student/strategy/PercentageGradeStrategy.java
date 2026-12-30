package com.example.student.strategy;

import org.springframework.stereotype.Component;

@Component("percentageGradeStrategy")
public class PercentageGradeStrategy implements GradeStrategy {

    @Override
    public String calculateGrade(int marks) {
        validateMarks(marks);

        if (marks >= 75) {
            return "A";
        } else if (marks >= 50) {
            return "D";
        }
        return "F";
    }

    private void validateMarks(int marks) {
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100");
        }
    }
}
