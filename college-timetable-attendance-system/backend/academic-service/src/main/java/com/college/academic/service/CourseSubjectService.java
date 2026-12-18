package com.college.academic.service;

import com.college.academic.entity.CourseSubject;
import com.college.academic.repository.CourseRepository;
import com.college.academic.repository.CourseSubjectRepository;
import com.college.academic.repository.SubjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseSubjectService {

    private final CourseSubjectRepository courseSubjectRepository;
    private final CourseRepository courseRepository;
    private final SubjectRepository subjectRepository;

    public CourseSubjectService(
            CourseSubjectRepository courseSubjectRepository,
            CourseRepository courseRepository,
            SubjectRepository subjectRepository) {
        this.courseSubjectRepository = courseSubjectRepository;
        this.courseRepository = courseRepository;
        this.subjectRepository = subjectRepository;
    }

    public CourseSubject createMapping(CourseSubject mapping) {

        validateMapping(mapping);

        if (courseSubjectRepository.existsByCourseIdAndSubjectId(
                mapping.getCourseId(), mapping.getSubjectId())) {
            throw new IllegalArgumentException(
                    "Subject is already mapped to this course");
        }

        return courseSubjectRepository.save(mapping);
    }

    public List<CourseSubject> getAllMappings() {
        return courseSubjectRepository.findAll();
    }

    public CourseSubject getMappingById(Long id) {
        return courseSubjectRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Course-subject mapping not found"));
    }

    public List<CourseSubject> getMappingsByCourse(Long courseId) {

        if (!courseRepository.existsById(courseId)) {
            throw new IllegalArgumentException("Invalid course ID");
        }

        return courseSubjectRepository.findByCourseId(courseId);
    }

    public List<CourseSubject> getMappingsBySubject(Long subjectId) {

        if (!subjectRepository.existsById(subjectId)) {
            throw new IllegalArgumentException("Invalid subject ID");
        }

        return courseSubjectRepository.findBySubjectId(subjectId);
    }

    public CourseSubject updateMapping(Long id, CourseSubject updatedMapping) {

        CourseSubject existingMapping = getMappingById(id);

        validateMapping(updatedMapping);

        if (courseSubjectRepository.existsByCourseIdAndSubjectId(
                updatedMapping.getCourseId(),
                updatedMapping.getSubjectId())
                && (!existingMapping.getCourseId().equals(
                updatedMapping.getCourseId())
                || !existingMapping.getSubjectId().equals(
                updatedMapping.getSubjectId()))) {
            throw new IllegalArgumentException(
                    "Subject is already mapped to this course");
        }

        existingMapping.setCourseId(updatedMapping.getCourseId());
        existingMapping.setSubjectId(updatedMapping.getSubjectId());

        return courseSubjectRepository.save(existingMapping);
    }

    public void deleteMapping(Long id) {
        CourseSubject mapping = getMappingById(id);
        courseSubjectRepository.delete(mapping);
    }

    private void validateMapping(CourseSubject mapping) {

        if (mapping.getCourseId() == null
                || !courseRepository.existsById(mapping.getCourseId())) {
            throw new IllegalArgumentException("Invalid course ID");
        }

        if (mapping.getSubjectId() == null
                || !subjectRepository.existsById(mapping.getSubjectId())) {
            throw new IllegalArgumentException("Invalid subject ID");
        }
    }
}

