package com.college.academic.service;

import com.college.academic.entity.Faculty;
import com.college.academic.repository.FacultyRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@Service
public class FacultyService {

    private final FacultyRepository facultyRepository;

    public FacultyService(FacultyRepository facultyRepository) {
        this.facultyRepository = facultyRepository;
    }

    public Faculty createFaculty(Faculty faculty) {

        validateFaculty(faculty);

        if (facultyRepository.existsByAuthUserId(faculty.getAuthUserId())) {
            throw new IllegalArgumentException(
                    "Auth user ID is already assigned to a faculty member");
        }

        String employeeCode = faculty.getEmployeeCode()
                .trim()
                .toUpperCase(Locale.ROOT);

        if (facultyRepository.existsByEmployeeCodeIgnoreCase(employeeCode)) {
            throw new IllegalArgumentException("Employee code already exists");
        }

        faculty.setEmployeeCode(employeeCode);
        faculty.setDesignation(faculty.getDesignation().trim());
        faculty.setDepartment(faculty.getDepartment().trim());

        return facultyRepository.save(faculty);
    }

    public List<Faculty> getAllFaculty() {
        return facultyRepository.findAll();
    }

    public Faculty getFacultyById(Long facultyId) {
        return facultyRepository.findById(facultyId)
                .orElseThrow(() -> new RuntimeException("Faculty not found"));
    }

    public Faculty updateFaculty(Long facultyId, Faculty updatedFaculty) {

        Faculty existingFaculty = getFacultyById(facultyId);

        validateFaculty(updatedFaculty);

        if (!existingFaculty.getAuthUserId().equals(
                updatedFaculty.getAuthUserId())
                && facultyRepository.existsByAuthUserId(
                updatedFaculty.getAuthUserId())) {
            throw new IllegalArgumentException(
                    "Auth user ID is already assigned to another faculty member");
        }

        String employeeCode = updatedFaculty.getEmployeeCode()
                .trim()
                .toUpperCase(Locale.ROOT);

        if (facultyRepository
                .existsByEmployeeCodeIgnoreCaseAndFacultyIdNot(
                        employeeCode, facultyId)) {
            throw new IllegalArgumentException("Employee code already exists");
        }

        existingFaculty.setAuthUserId(updatedFaculty.getAuthUserId());
        existingFaculty.setEmployeeCode(employeeCode);
        existingFaculty.setDesignation(updatedFaculty.getDesignation().trim());
        existingFaculty.setDepartment(updatedFaculty.getDepartment().trim());
        existingFaculty.setIsActive(updatedFaculty.getIsActive());

        return facultyRepository.save(existingFaculty);
    }

    public void deleteFaculty(Long facultyId) {
        Faculty faculty = getFacultyById(facultyId);
        facultyRepository.delete(faculty);
    }

    private void validateFaculty(Faculty faculty) {

        if (faculty.getAuthUserId() == null) {
            throw new IllegalArgumentException("Auth user ID is required");
        }

        if (faculty.getEmployeeCode() == null
                || faculty.getEmployeeCode().isBlank()) {
            throw new IllegalArgumentException("Employee code is required");
        }

        if (faculty.getDesignation() == null
                || faculty.getDesignation().isBlank()) {
            throw new IllegalArgumentException("Designation is required");
        }

        if (faculty.getDepartment() == null
                || faculty.getDepartment().isBlank()) {
            throw new IllegalArgumentException("Department is required");
        }
    }
}
