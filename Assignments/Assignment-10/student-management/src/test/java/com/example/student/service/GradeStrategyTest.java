package com.example.student.service;

import com.example.student.strategy.GradePointStrategy;
import com.example.student.strategy.PercentageGradeStrategy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GradeStrategyTest {

    private final PercentageGradeStrategy percentageStrategy =
            new PercentageGradeStrategy();
    private final GradePointStrategy gradePointStrategy =
            new GradePointStrategy();

    @Test
    void percentageStrategyShouldCalculateGrades() {
        assertEquals("A", percentageStrategy.calculateGrade(85));
        assertEquals("D", percentageStrategy.calculateGrade(60));
        assertEquals("F", percentageStrategy.calculateGrade(40));
    }

    @Test
    void gradePointStrategyShouldCalculateGrades() {
        assertEquals("A", gradePointStrategy.calculateGrade(95));
        assertEquals("B", gradePointStrategy.calculateGrade(85));
        assertEquals("C", gradePointStrategy.calculateGrade(75));
        assertEquals("D", gradePointStrategy.calculateGrade(65));
        assertEquals("F", gradePointStrategy.calculateGrade(45));
    }

    @Test
    void bothStrategiesShouldRejectInvalidMarks() {
        assertThrows(IllegalArgumentException.class,
                () -> percentageStrategy.calculateGrade(101));
        assertThrows(IllegalArgumentException.class,
                () -> gradePointStrategy.calculateGrade(-1));
    }
}
