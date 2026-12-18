package com.college.academic.controller;

import com.college.academic.entity.CourseSubject;
import com.college.academic.service.CourseSubjectService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/course-subjects")
public class CourseSubjectController {

    private final CourseSubjectService courseSubjectService;

    public CourseSubjectController(
            CourseSubjectService courseSubjectService) {
        this.courseSubjectService = courseSubjectService;
    }

    @PostMapping
    public ResponseEntity<CourseSubject> createMapping(
            @RequestBody CourseSubject mapping) {
        CourseSubject savedMapping =
                courseSubjectService.createMapping(mapping);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedMapping);
    }

    @GetMapping
    public ResponseEntity<List<CourseSubject>> getAllMappings() {
        return ResponseEntity.ok(
                courseSubjectService.getAllMappings());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseSubject> getMappingById(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                courseSubjectService.getMappingById(id));
    }

    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<CourseSubject>> getMappingsByCourse(
            @PathVariable Long courseId) {
        return ResponseEntity.ok(
                courseSubjectService.getMappingsByCourse(courseId));
    }

    @GetMapping("/subject/{subjectId}")
    public ResponseEntity<List<CourseSubject>> getMappingsBySubject(
            @PathVariable Long subjectId) {
        return ResponseEntity.ok(
                courseSubjectService.getMappingsBySubject(subjectId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourseSubject> updateMapping(
            @PathVariable Long id,
            @RequestBody CourseSubject mapping) {
        return ResponseEntity.ok(
                courseSubjectService.updateMapping(id, mapping));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMapping(
            @PathVariable Long id) {
        courseSubjectService.deleteMapping(id);
        return ResponseEntity.noContent().build();
    }
}

