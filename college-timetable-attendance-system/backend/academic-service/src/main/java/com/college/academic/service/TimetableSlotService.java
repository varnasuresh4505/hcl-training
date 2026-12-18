package com.college.academic.service;

import com.college.academic.entity.Section;
import com.college.academic.entity.TimetableSlot;
import com.college.academic.repository.CourseSubjectRepository;
import com.college.academic.repository.FacultyRepository;
import com.college.academic.repository.RoomRepository;
import com.college.academic.repository.SectionRepository;
import com.college.academic.repository.SubjectRepository;
import com.college.academic.repository.TimetableSlotRepository;
import com.college.academic.strategy.ClashRule;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.Set;

@Service
public class TimetableSlotService {

    private final TimetableSlotRepository timetableSlotRepository;
    private final SectionRepository sectionRepository;
    private final SubjectRepository subjectRepository;
    private final FacultyRepository facultyRepository;
    private final RoomRepository roomRepository;
    private final CourseSubjectRepository courseSubjectRepository;
    private final List<ClashRule> clashRules;

    private static final Set<String> VALID_DAYS = Set.of(
            "MONDAY", "TUESDAY", "WEDNESDAY",
            "THURSDAY", "FRIDAY", "SATURDAY"
    );

    public TimetableSlotService(
            TimetableSlotRepository timetableSlotRepository,
            SectionRepository sectionRepository,
            SubjectRepository subjectRepository,
            FacultyRepository facultyRepository,
            RoomRepository roomRepository,
            CourseSubjectRepository courseSubjectRepository,
            List<ClashRule> clashRules) {

        this.timetableSlotRepository = timetableSlotRepository;
        this.sectionRepository = sectionRepository;
        this.subjectRepository = subjectRepository;
        this.facultyRepository = facultyRepository;
        this.roomRepository = roomRepository;
        this.courseSubjectRepository = courseSubjectRepository;
        this.clashRules = clashRules;
    }

    public TimetableSlot createSlot(TimetableSlot slot) {

        validateSlot(slot);
        checkClashes(slot, null);

        return timetableSlotRepository.save(slot);
    }

    public List<TimetableSlot> getAllSlots() {
        return timetableSlotRepository.findAll();
    }

    public TimetableSlot getSlotById(Long slotId) {
        return timetableSlotRepository.findById(slotId)
                .orElseThrow(() ->
                        new RuntimeException("Timetable slot not found"));
    }

    public List<TimetableSlot> getSlotsBySection(Long sectionId) {

        if (!sectionRepository.existsById(sectionId)) {
            throw new IllegalArgumentException("Invalid section ID");
        }

        return timetableSlotRepository.findBySectionId(sectionId);
    }

    public TimetableSlot updateSlot(
            Long slotId, TimetableSlot updatedSlot) {

        TimetableSlot existingSlot = getSlotById(slotId);

        validateSlot(updatedSlot);
        checkClashes(updatedSlot, slotId);

        existingSlot.setSectionId(updatedSlot.getSectionId());
        existingSlot.setSubjectId(updatedSlot.getSubjectId());
        existingSlot.setFacultyId(updatedSlot.getFacultyId());
        existingSlot.setRoomId(updatedSlot.getRoomId());
        existingSlot.setDayOfWeek(updatedSlot.getDayOfWeek());
        existingSlot.setPeriodNumber(updatedSlot.getPeriodNumber());
        existingSlot.setStartTime(updatedSlot.getStartTime());
        existingSlot.setEndTime(updatedSlot.getEndTime());
        existingSlot.setAcademicYear(updatedSlot.getAcademicYear());
        existingSlot.setSemester(updatedSlot.getSemester());

        return timetableSlotRepository.save(existingSlot);
    }

    public void deleteSlot(Long slotId) {
        TimetableSlot slot = getSlotById(slotId);
        timetableSlotRepository.delete(slot);
    }

    private void validateSlot(TimetableSlot slot) {

        if (slot.getSectionId() == null) {
            throw new IllegalArgumentException("Section ID is required");
        }

        Section section = sectionRepository.findById(slot.getSectionId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Invalid section ID"));

        if (slot.getSubjectId() == null
                || !subjectRepository.existsById(slot.getSubjectId())) {
            throw new IllegalArgumentException("Invalid subject ID");
        }

        if (!courseSubjectRepository.existsByCourseIdAndSubjectId(
                section.getCourseId(), slot.getSubjectId())) {
            throw new IllegalArgumentException(
                    "Subject is not mapped to this course");
        }

        if (slot.getFacultyId() == null
                || !facultyRepository.existsById(slot.getFacultyId())) {
            throw new IllegalArgumentException("Invalid faculty ID");
        }

        if (slot.getRoomId() == null
                || !roomRepository.existsById(slot.getRoomId())) {
            throw new IllegalArgumentException("Invalid room ID");
        }

        if (slot.getDayOfWeek() == null
                || !VALID_DAYS.contains(
                slot.getDayOfWeek().trim().toUpperCase(Locale.ROOT))) {
            throw new IllegalArgumentException(
                    "Invalid day of week");
        }

        if (slot.getPeriodNumber() == null
                || slot.getPeriodNumber() <= 0) {
            throw new IllegalArgumentException(
                    "Period number must be greater than zero");
        }

        if (slot.getStartTime() == null
                || slot.getEndTime() == null
                || !slot.getStartTime().isBefore(slot.getEndTime())) {
            throw new IllegalArgumentException(
                    "Start time must be before end time");
        }

        if (slot.getAcademicYear() == null
                || slot.getAcademicYear().isBlank()) {
            throw new IllegalArgumentException(
                    "Academic year is required");
        }

        if (slot.getSemester() == null
                || slot.getSemester() < 1
                || slot.getSemester() > 8) {
            throw new IllegalArgumentException(
                    "Semester must be between 1 and 8");
        }

        if (!section.getAcademicYear().equals(
                slot.getAcademicYear().trim())
                || !section.getSemester().equals(slot.getSemester())) {
            throw new IllegalArgumentException(
                    "Timetable academic year and semester must match the section");
        }

        slot.setDayOfWeek(
                slot.getDayOfWeek().trim().toUpperCase(Locale.ROOT));
        slot.setAcademicYear(slot.getAcademicYear().trim());
    }

    private void checkClashes(
            TimetableSlot slot, Long excludeSlotId) {

        for (ClashRule rule : clashRules) {
            if (rule.hasClash(slot, excludeSlotId)) {
                throw new IllegalArgumentException(
                        "Timetable clash detected");
            }
        }
    }
}

