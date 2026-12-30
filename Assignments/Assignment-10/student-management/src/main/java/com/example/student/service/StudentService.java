package com.example.student.service;

import com.example.student.model.Student;
import com.example.student.exception.StudentNotFoundException;
import com.example.student.notification.StudentEmailSender;
import com.example.student.repository.StudentRepository;
import com.example.student.strategy.GradeStrategy;
import com.example.student.validation.StudentValidator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private static final Logger logger =
            LoggerFactory.getLogger(StudentService.class);

    private final StudentRepository studentRepository;
    private final StudentValidator studentValidator;
    private final GradeStrategy gradeStrategy;
    private final StudentEmailSender studentEmailSender;

    public StudentService(
            StudentRepository studentRepository,
            StudentValidator studentValidator,
            @Qualifier("percentageGradeStrategy") GradeStrategy gradeStrategy,
            StudentEmailSender studentEmailSender) {

        this.studentRepository = studentRepository;
        this.studentValidator = studentValidator;
        this.gradeStrategy = gradeStrategy;
        this.studentEmailSender = studentEmailSender;
    }

    public Student addStudent(Student student) {
        logger.info("Student creation requested");

        studentValidator.validate(student);
        Student savedStudent = studentRepository.save(student);
        studentEmailSender.sendWelcomeEmail(savedStudent);

        logger.info("Student created successfully with id={}", savedStudent.getId());
        return savedStudent;
    }

    public Student getStudentById(Long id) {
        logger.debug("Looking up student with id={}", id);

        return studentRepository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("Student lookup failed: no student found with id={}", id);
                    return new StudentNotFoundException(
                            "Student not found with ID: " + id);
                });
    }

    public List<Student> getAllStudents() {
        logger.debug("Retrieving all students");
        List<Student> students = studentRepository.findAll();
        logger.info("Retrieved {} student record(s)", students.size());
        return students;
    }

    public String getStudentGrade(Long id) {
        Student student = getStudentById(id);
        String grade = gradeStrategy.calculateGrade(student.getMarks());
        logger.debug("Grade calculation completed for student id={}", id);
        return grade;
    }
}
