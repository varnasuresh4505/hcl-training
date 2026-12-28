package com.example.student.service;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.junit.jupiter.api.Assertions.assertThrows;

class GradeCalculatorTest {

    private final GradeCalculator gradeCalculator =
            new GradeCalculator();

    @ParameterizedTest
    @CsvSource({
            "0, F",
            "49, F",
            "50, D",
            "74, D",
            "75, A",
            "100, A"
    })
    void shouldCalculateGradeCorrectly(
            int marks,
            String expectedGrade) {

        String actualGrade =
                gradeCalculator.calculateGrade(marks);

        assertEquals(expectedGrade, actualGrade);
    }

    @ParameterizedTest
    @CsvSource({
            "-1",
            "101"
    })
    void shouldRejectInvalidMarks(int marks) {

        assertThrows(
                IllegalArgumentException.class,
                () -> gradeCalculator.calculateGrade(marks)
        );
    }
}
