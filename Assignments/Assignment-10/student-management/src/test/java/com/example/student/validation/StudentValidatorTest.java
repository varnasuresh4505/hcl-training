package com.example.student.validation;

import com.example.student.model.Student;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentValidatorTest {

    private final StudentValidator validator = new StudentValidator();

    @Test
    void shouldAcceptValidStudent() {
        assertDoesNotThrow(() ->
                validator.validate(new Student("Varna", "varna@example.com", 85)));
    }

    @Test
    void shouldRejectBlankName() {
        assertThrows(IllegalArgumentException.class,
                () -> validator.validate(new Student(" ", "varna@example.com", 85)));
    }

    @Test
    void shouldRejectInvalidEmail() {
        assertThrows(IllegalArgumentException.class,
                () -> validator.validate(new Student("Varna", "invalid-email", 85)));
    }

    @Test
    void shouldRejectMarksOutsideRange() {
        assertThrows(IllegalArgumentException.class,
                () -> validator.validate(new Student("Varna", "varna@example.com", 101)));
    }
}
