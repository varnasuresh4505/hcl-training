package com.college.academic.service;

import com.college.academic.entity.Section;
import com.college.academic.repository.CourseRepository;
import com.college.academic.repository.SectionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@Service
public class SectionService {

    private final SectionRepository sectionRepository;
    private final CourseRepository courseRepository;

    public SectionService(
            SectionRepository sectionRepository,
            CourseRepository courseRepository) {
        this.sectionRepository = sectionRepository;
        this.courseRepository = courseRepository;
    }

    public Section createSection(Section section) {

        validateSection(section);

        String sectionName = section.getSectionName()
                .trim()
                .toUpperCase(Locale.ROOT);

        String academicYear = section.getAcademicYear().trim();

        if (sectionRepository
                .existsBySectionNameIgnoreCaseAndCourseIdAndAcademicYearAndSemester(
                        sectionName,
                        section.getCourseId(),
                        academicYear,
                        section.getSemester())) {
            throw new IllegalArgumentException("Section already exists");
        }

        section.setSectionName(sectionName);
        section.setAcademicYear(academicYear);

        return sectionRepository.save(section);
    }

    public List<Section> getAllSections() {
        return sectionRepository.findAll();
    }

    public Section getSectionById(Long sectionId) {
        return sectionRepository.findById(sectionId)
                .orElseThrow(() -> new RuntimeException("Section not found"));
    }

    public Section updateSection(Long sectionId, Section updatedSection) {

        Section existingSection = getSectionById(sectionId);

        validateSection(updatedSection);

        String sectionName = updatedSection.getSectionName()
                .trim()
                .toUpperCase(Locale.ROOT);

        String academicYear = updatedSection.getAcademicYear().trim();

        if (sectionRepository
                .existsBySectionNameIgnoreCaseAndCourseIdAndAcademicYearAndSemesterAndSectionIdNot(
                        sectionName,
                        updatedSection.getCourseId(),
                        academicYear,
                        updatedSection.getSemester(),
                        sectionId)) {
            throw new IllegalArgumentException("Section already exists");
        }

        existingSection.setSectionName(sectionName);
        existingSection.setCourseId(updatedSection.getCourseId());
        existingSection.setAcademicYear(academicYear);
        existingSection.setSemester(updatedSection.getSemester());
        existingSection.setIsActive(updatedSection.getIsActive());

        return sectionRepository.save(existingSection);
    }

    public void deleteSection(Long sectionId) {
        Section section = getSectionById(sectionId);
        sectionRepository.delete(section);
    }

    private void validateSection(Section section) {

        if (section.getSectionName() == null
                || section.getSectionName().isBlank()) {
            throw new IllegalArgumentException("Section name is required");
        }

        if (section.getCourseId() == null
                || !courseRepository.existsById(section.getCourseId())) {
            throw new IllegalArgumentException("Invalid course ID");
        }

        if (section.getAcademicYear() == null
                || section.getAcademicYear().isBlank()) {
            throw new IllegalArgumentException("Academic year is required");
        }

        if (section.getSemester() == null
                || section.getSemester() < 1
                || section.getSemester() > 8) {
            throw new IllegalArgumentException(
                    "Semester must be between 1 and 8");
        }
    }
}

