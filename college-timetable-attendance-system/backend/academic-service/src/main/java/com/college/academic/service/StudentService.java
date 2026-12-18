package com.college.academic.service;

import com.college.academic.entity.Section;
import com.college.academic.entity.Student;
import com.college.academic.repository.CourseRepository;
import com.college.academic.repository.SectionRepository;
import com.college.academic.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final SectionRepository sectionRepository;

    public StudentService(
            StudentRepository studentRepository,
            CourseRepository courseRepository,
            SectionRepository sectionRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.sectionRepository = sectionRepository;
    }

    public Student createStudent(Student student) {

        validateStudent(student);

        if (studentRepository.existsByAuthUserId(student.getAuthUserId())) {
            throw new IllegalArgumentException(
                    "Auth user ID is already assigned to a student");
        }

        String registerNumber = student.getRegisterNumber()
                .trim()
                .toUpperCase(Locale.ROOT);

        if (studentRepository.existsByRegisterNumberIgnoreCase(registerNumber)) {
            throw new IllegalArgumentException(
                    "Register number already exists");
        }

        student.setRegisterNumber(registerNumber);

        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long studentId) {
        return studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    public List<Student> getStudentsBySection(Long sectionId) {

        if (!sectionRepository.existsById(sectionId)) {
            throw new IllegalArgumentException("Invalid section ID");
        }

        return studentRepository.findBySectionId(sectionId);
    }

    public Student updateStudent(Long studentId, Student updatedStudent) {

        Student existingStudent = getStudentById(studentId);

        validateStudent(updatedStudent);

        if (!existingStudent.getAuthUserId().equals(
                updatedStudent.getAuthUserId())
                && studentRepository.existsByAuthUserId(
                updatedStudent.getAuthUserId())) {
            throw new IllegalArgumentException(
                    "Auth user ID is already assigned to another student");
        }

        String registerNumber = updatedStudent.getRegisterNumber()
                .trim()
                .toUpperCase(Locale.ROOT);

        if (studentRepository
                .existsByRegisterNumberIgnoreCaseAndStudentIdNot(
                        registerNumber, studentId)) {
            throw new IllegalArgumentException(
                    "Register number already exists");
        }

        existingStudent.setAuthUserId(updatedStudent.getAuthUserId());
        existingStudent.setRegisterNumber(registerNumber);
        existingStudent.setCourseId(updatedStudent.getCourseId());
        existingStudent.setSectionId(updatedStudent.getSectionId());
        existingStudent.setAdmissionYear(updatedStudent.getAdmissionYear());
        existingStudent.setIsActive(updatedStudent.getIsActive());

        return studentRepository.save(existingStudent);
    }

    public void deleteStudent(Long studentId) {
        Student student = getStudentById(studentId);
        studentRepository.delete(student);
    }

    private void validateStudent(Student student) {

        if (student.getAuthUserId() == null) {
            throw new IllegalArgumentException("Auth user ID is required");
        }

        if (student.getRegisterNumber() == null
                || student.getRegisterNumber().isBlank()) {
            throw new IllegalArgumentException("Register number is required");
        }

        if (student.getCourseId() == null
                || !courseRepository.existsById(student.getCourseId())) {
            throw new IllegalArgumentException("Invalid course ID");
        }

        if (student.getSectionId() == null) {
            throw new IllegalArgumentException("Section ID is required");
        }

        Section section = sectionRepository.findById(student.getSectionId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Invalid section ID"));

        if (!section.getCourseId().equals(student.getCourseId())) {
            throw new IllegalArgumentException(
                    "Section does not belong to the selected course");
        }

        if (student.getAdmissionYear() == null
                || student.getAdmissionYear() < 2000) {
            throw new IllegalArgumentException("Invalid admission year");
        }
    }
}
