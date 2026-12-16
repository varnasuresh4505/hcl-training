package com.example.student.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public class StudentPatchRequest {

    @Size(min = 2, message = "Name must have at least 2 characters")
    private String name;

    @Email(message = "Enter a valid email")
    private String email;

    @Size(min = 2, message = "Course must have at least 2 characters")
    private String course;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }
}
