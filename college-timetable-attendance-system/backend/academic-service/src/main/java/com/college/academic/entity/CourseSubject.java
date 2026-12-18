package com.college.academic.entity;

import jakarta.persistence.*;

@Entity
@Table(
        name = "course_subject",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_course_subject",
                        columnNames = {"course_id", "subject_id"}
                )
        }
)
public class CourseSubject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "course_subject_id")
    private Long courseSubjectId;

    @Column(name = "course_id", nullable = false)
    private Long courseId;

    @Column(name = "subject_id", nullable = false)
    private Long subjectId;

    public CourseSubject() {
    }

    public Long getCourseSubjectId() {
        return courseSubjectId;
    }

    public void setCourseSubjectId(Long courseSubjectId) {
        this.courseSubjectId = courseSubjectId;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public Long getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(Long subjectId) {
        this.subjectId = subjectId;
    }
}
