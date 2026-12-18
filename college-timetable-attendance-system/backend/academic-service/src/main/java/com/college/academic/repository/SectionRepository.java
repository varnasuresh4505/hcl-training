package com.college.academic.repository;

import com.college.academic.entity.Section;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SectionRepository extends JpaRepository<Section, Long> {

    boolean existsBySectionNameIgnoreCaseAndCourseIdAndAcademicYearAndSemester(
            String sectionName,
            Long courseId,
            String academicYear,
            Integer semester
    );

    boolean existsBySectionNameIgnoreCaseAndCourseIdAndAcademicYearAndSemesterAndSectionIdNot(
            String sectionName,
            Long courseId,
            String academicYear,
            Integer semester,
            Long sectionId
    );
}