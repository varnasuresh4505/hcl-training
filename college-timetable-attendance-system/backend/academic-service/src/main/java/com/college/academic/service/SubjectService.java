package com.college.academic.service;

import com.college.academic.entity.Subject;
import com.college.academic.repository.SubjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@Service
public class SubjectService {

    private final SubjectRepository subjectRepository;

    public SubjectService(SubjectRepository subjectRepository) {
        this.subjectRepository = subjectRepository;
    }

    public Subject createSubject(Subject subject) {

        validateSubject(subject);

        String subjectCode = subject.getSubjectCode()
                .trim()
                .toUpperCase(Locale.ROOT);

        if (subjectRepository.existsBySubjectCodeIgnoreCase(subjectCode)) {
            throw new IllegalArgumentException(
                    "Subject code already exists");
        }

        subject.setSubjectCode(subjectCode);
        subject.setSubjectName(subject.getSubjectName().trim());

        return subjectRepository.save(subject);
    }

    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }

    public Subject getSubjectById(Long subjectId) {
        return subjectRepository.findById(subjectId)
                .orElseThrow(() -> new RuntimeException("Subject not found"));
    }

    public Subject updateSubject(Long subjectId, Subject updatedSubject) {

        Subject existingSubject = getSubjectById(subjectId);

        validateSubject(updatedSubject);

        String subjectCode = updatedSubject.getSubjectCode()
                .trim()
                .toUpperCase(Locale.ROOT);

        if (subjectRepository
                .existsBySubjectCodeIgnoreCaseAndSubjectIdNot(
                        subjectCode, subjectId)) {
            throw new IllegalArgumentException(
                    "Subject code already exists");
        }

        existingSubject.setSubjectCode(subjectCode);
        existingSubject.setSubjectName(updatedSubject.getSubjectName().trim());
        existingSubject.setSemester(updatedSubject.getSemester());
        existingSubject.setCredits(updatedSubject.getCredits());
        existingSubject.setIsActive(updatedSubject.getIsActive());

        return subjectRepository.save(existingSubject);
    }

    public void deleteSubject(Long subjectId) {
        Subject subject = getSubjectById(subjectId);
        subjectRepository.delete(subject);
    }

    private void validateSubject(Subject subject) {

        if (subject.getSubjectCode() == null
                || subject.getSubjectCode().isBlank()) {
            throw new IllegalArgumentException("Subject code is required");
        }

        if (subject.getSubjectName() == null
                || subject.getSubjectName().isBlank()) {
            throw new IllegalArgumentException("Subject name is required");
        }

        if (subject.getSemester() == null
                || subject.getSemester() < 1
                || subject.getSemester() > 8) {
            throw new IllegalArgumentException(
                    "Semester must be between 1 and 8");
        }

        if (subject.getCredits() == null
                || subject.getCredits() <= 0) {
            throw new IllegalArgumentException(
                    "Credits must be greater than zero");
        }
    }
}
