package com.college.academic.service;

import com.college.academic.entity.Course;
import com.college.academic.repository.CourseRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    // Create a new course
    public Course createCourse(Course course) {

        String courseCode = course.getCourseCode()
                .trim()
                .toUpperCase(Locale.ROOT);

        if (courseRepository.existsByCourseCodeIgnoreCase(courseCode)) {
            throw new IllegalArgumentException(
                    "Course code already exists"
            );
        }

        course.setCourseCode(courseCode);

        return courseRepository.save(course);
    }

    // Get all courses
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    // Get course by ID
    public Course getCourseById(Long courseId) {
        return courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new RuntimeException("Course not found"));
    }

    // Update an existing course
    public Course updateCourse(Long courseId, Course updatedCourse) {

        Course existingCourse = getCourseById(courseId);

        String courseCode = updatedCourse.getCourseCode()
                .trim()
                .toUpperCase(Locale.ROOT);

        if (courseRepository.existsByCourseCodeIgnoreCaseAndCourseIdNot(
                courseCode, courseId)) {

            throw new IllegalArgumentException(
                    "Course code already exists"
            );
        }

        existingCourse.setCourseName(updatedCourse.getCourseName());
        existingCourse.setCourseCode(courseCode);
        existingCourse.setDurationYears(updatedCourse.getDurationYears());
        existingCourse.setIsActive(updatedCourse.getIsActive());

        return courseRepository.save(existingCourse);
    }

    // Delete a course
    public void deleteCourse(Long courseId) {

        Course course = getCourseById(courseId);

        courseRepository.delete(course);
    }
}
