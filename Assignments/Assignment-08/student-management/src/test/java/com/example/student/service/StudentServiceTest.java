package com.example.student.service;

import com.example.student.model.Student;
import com.example.student.repository.StudentRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private GradeCalculator gradeCalculator;

    @InjectMocks
    private StudentService studentService;

    @Test
    void shouldAddStudentSuccessfully() {

        Student student = new Student(
                "Varna",
                "varna@gmail.com",
                85
        );

        when(gradeCalculator.calculateGrade(85))
                .thenReturn("A");

        when(studentRepository.save(student))
                .thenReturn(student);

        Student result = studentService.addStudent(student);

        assertNotNull(result);
        assertEquals("Varna", result.getName());

        verify(studentRepository, times(1)).save(student);
    }

    @Test
    void shouldGetStudentById() {

        Student student = new Student(
                "Varna",
                "varna@gmail.com",
                85
        );

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        Student result = studentService.getStudentById(1L);

        assertNotNull(result);
        assertEquals("Varna", result.getName());

        verify(studentRepository).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenStudentNotFound() {

        when(studentRepository.findById(10L))
                .thenReturn(Optional.empty());

        assertThrows(
                RuntimeException.class,
                () -> studentService.getStudentById(10L)
        );

        verify(studentRepository).findById(10L);
    }

    @Test
    void shouldGetAllStudents() {

        List<Student> students = List.of(
                new Student("Varna", "varna@gmail.com", 85),
                new Student("Arun", "arun@gmail.com", 65)
        );

        when(studentRepository.findAll())
                .thenReturn(students);

        List<Student> result = studentService.getAllStudents();

        assertEquals(2, result.size());

        verify(studentRepository).findAll();
    }

    @Test
    void shouldCalculateStudentGrade() {

        Student student = new Student(
                "Varna",
                "varna@gmail.com",
                85
        );

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        when(gradeCalculator.calculateGrade(85))
                .thenReturn("A");

        String result = studentService.getStudentGrade(1L);

        assertEquals("A", result);

        verify(studentRepository).findById(1L);
        verify(gradeCalculator).calculateGrade(85);
    }

    @Test
    void shouldNotSaveStudentWhenMarksAreInvalid() {

        Student student = new Student(
                "Varna",
                "varna@gmail.com",
                150
        );

        when(gradeCalculator.calculateGrade(150))
                .thenThrow(new IllegalArgumentException(
                        "Marks must be between 0 and 100"
                ));

        assertThrows(
                IllegalArgumentException.class,
                () -> studentService.addStudent(student)
        );

        verify(studentRepository, never()).save(any(Student.class));
    }
}
