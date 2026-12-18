package com.college.academic.repository;

import com.college.academic.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    boolean existsByAuthUserId(Long authUserId);

    boolean existsByRegisterNumberIgnoreCase(String registerNumber);

    boolean existsByRegisterNumberIgnoreCaseAndStudentIdNot(
            String registerNumber,
            Long studentId
    );

    List<Student> findBySectionId(Long sectionId);
}
