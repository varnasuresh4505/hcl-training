package com.college.academic.repository;

import com.college.academic.entity.CourseSubject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseSubjectRepository
        extends JpaRepository<CourseSubject, Long> {

    boolean existsByCourseIdAndSubjectId(
            Long courseId,
            Long subjectId
    );

    List<CourseSubject> findByCourseId(Long courseId);

    List<CourseSubject> findBySubjectId(Long subjectId);
}
