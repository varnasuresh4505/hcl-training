package com.college.academic.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "substitution")
public class Substitution {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "substitution_id")
    private Long substitutionId;

    @Column(name = "slot_id", nullable = false)
    private Long slotId;

    @Column(name = "original_faculty_id", nullable = false)
    private Long originalFacultyId;

    @Column(name = "substitute_faculty_id", nullable = false)
    private Long substituteFacultyId;

    @Column(name = "substitution_date", nullable = false)
    private LocalDate substitutionDate;

    @Column(name = "reason", nullable = false)
    private String reason;

    @Column(name = "assigned_by", nullable = false)
    private Long assignedBy;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    public Substitution() {
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    // Getters and Setters

    public Long getSubstitutionId() {
        return substitutionId;
    }

    public void setSubstitutionId(Long substitutionId) {
        this.substitutionId = substitutionId;
    }

    public Long getSlotId() {
        return slotId;
    }

    public void setSlotId(Long slotId) {
        this.slotId = slotId;
    }

    public Long getOriginalFacultyId() {
        return originalFacultyId;
    }

    public void setOriginalFacultyId(Long originalFacultyId) {
        this.originalFacultyId = originalFacultyId;
    }

    public Long getSubstituteFacultyId() {
        return substituteFacultyId;
    }

    public void setSubstituteFacultyId(Long substituteFacultyId) {
        this.substituteFacultyId = substituteFacultyId;
    }

    public LocalDate getSubstitutionDate() {
        return substitutionDate;
    }

    public void setSubstitutionDate(LocalDate substitutionDate) {
        this.substitutionDate = substitutionDate;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public Long getAssignedBy() {
        return assignedBy;
    }

    public void setAssignedBy(Long assignedBy) {
        this.assignedBy = assignedBy;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}