package com.college.academic.repository;

import com.college.academic.entity.Faculty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FacultyRepository extends JpaRepository<Faculty, Long> {

    boolean existsByAuthUserId(Long authUserId);

    boolean existsByEmployeeCodeIgnoreCase(String employeeCode);

    boolean existsByEmployeeCodeIgnoreCaseAndFacultyIdNot(
            String employeeCode,
            Long facultyId
    );
}

