package com.example.student.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class GradeCalculator {

    private static final Logger logger =
            LoggerFactory.getLogger(GradeCalculator.class);

    public String calculateGrade(int marks) {

        if (marks < 0 || marks > 100) {
            logger.warn("Grade validation failed: marks must be between 0 and 100");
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
