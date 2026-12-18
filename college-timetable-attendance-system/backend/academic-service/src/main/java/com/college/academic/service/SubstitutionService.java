package com.college.academic.service;

import com.college.academic.entity.Substitution;
import com.college.academic.entity.TimetableSlot;
import com.college.academic.repository.FacultyRepository;
import com.college.academic.repository.SubstitutionRepository;
import com.college.academic.repository.TimetableSlotRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class SubstitutionService {

    private final SubstitutionRepository substitutionRepository;
    private final TimetableSlotRepository timetableSlotRepository;
    private final FacultyRepository facultyRepository;

    public SubstitutionService(
            SubstitutionRepository substitutionRepository,
            TimetableSlotRepository timetableSlotRepository,
            FacultyRepository facultyRepository) {

        this.substitutionRepository = substitutionRepository;
        this.timetableSlotRepository = timetableSlotRepository;
        this.facultyRepository = facultyRepository;
    }

    public Substitution createSubstitution(Substitution substitution) {

        validateSubstitution(substitution);

        if (substitutionRepository.existsBySlotIdAndSubstitutionDate(
                substitution.getSlotId(),
                substitution.getSubstitutionDate())) {
            throw new IllegalArgumentException(
                    "Substitution already exists for this slot and date");
        }

        TimetableSlot slot = timetableSlotRepository
                .findById(substitution.getSlotId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Invalid timetable slot"));

        if (!slot.getFacultyId().equals(
                substitution.getOriginalFacultyId())) {
            throw new IllegalArgumentException(
                    "Original faculty does not match the timetable slot");
        }

        return substitutionRepository.save(substitution);
    }

    public List<Substitution> getAllSubstitutions() {
        return substitutionRepository.findAll();
    }

    public Substitution getSubstitutionById(Long id) {
        return substitutionRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Substitution not found"));
    }

    public List<Substitution> getSubstitutionsBySlot(Long slotId) {

        if (!timetableSlotRepository.existsById(slotId)) {
            throw new IllegalArgumentException("Invalid timetable slot ID");
        }

        return substitutionRepository.findBySlotId(slotId);
    }

    public List<Substitution> getSubstitutionsByDate(LocalDate date) {

        if (date == null) {
            throw new IllegalArgumentException("Date is required");
        }

        return substitutionRepository.findBySubstitutionDate(date);
    }

    public void deleteSubstitution(Long id) {
        Substitution substitution = getSubstitutionById(id);
        substitutionRepository.delete(substitution);
    }

    private void validateSubstitution(Substitution substitution) {

        if (substitution.getSlotId() == null
                || !timetableSlotRepository.existsById(
                substitution.getSlotId())) {
            throw new IllegalArgumentException("Invalid timetable slot ID");
        }

        if (substitution.getOriginalFacultyId() == null
                || !facultyRepository.existsById(
                substitution.getOriginalFacultyId())) {
            throw new IllegalArgumentException("Invalid original faculty ID");
        }

        if (substitution.getSubstituteFacultyId() == null
                || !facultyRepository.existsById(
                substitution.getSubstituteFacultyId())) {
            throw new IllegalArgumentException("Invalid substitute faculty ID");
        }

        if (substitution.getOriginalFacultyId().equals(
                substitution.getSubstituteFacultyId())) {
            throw new IllegalArgumentException(
                    "Original and substitute faculty cannot be the same");
        }

        if (substitution.getSubstitutionDate() == null) {
            throw new IllegalArgumentException(
                    "Substitution date is required");
        }

        if (substitution.getReason() == null
                || substitution.getReason().isBlank()) {
            throw new IllegalArgumentException(
                    "Substitution reason is required");
        }

        if (substitution.getAssignedBy() == null
                || substitution.getAssignedBy() <= 0) {
            throw new IllegalArgumentException(
                    "Assigned by user ID is required");
        }

        substitution.setReason(substitution.getReason().trim());
    }
}