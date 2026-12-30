package com.example.student.strategy;

/**
 * Abstraction for interchangeable student grading algorithms.
 */
public interface GradeStrategy {

    String calculateGrade(int marks);
}
