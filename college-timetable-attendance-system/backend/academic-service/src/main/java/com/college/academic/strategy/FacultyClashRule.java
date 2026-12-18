package com.college.academic.strategy;

import com.college.academic.entity.TimetableSlot;
import com.college.academic.repository.TimetableSlotRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FacultyClashRule implements ClashRule {

    private final TimetableSlotRepository timetableSlotRepository;

    public FacultyClashRule(
            TimetableSlotRepository timetableSlotRepository) {
        this.timetableSlotRepository = timetableSlotRepository;
    }

    @Override
    public boolean hasClash(TimetableSlot slot, Long excludeSlotId) {

        List<TimetableSlot> facultySlots =
                timetableSlotRepository.findByFacultyId(
                        slot.getFacultyId());

        return facultySlots.stream().anyMatch(existing ->

                !existing.getSlotId().equals(excludeSlotId)
                        && existing.getDayOfWeek().equalsIgnoreCase(
                        slot.getDayOfWeek())
                        && existing.getPeriodNumber().equals(
                        slot.getPeriodNumber())
                        && existing.getAcademicYear().equals(
                        slot.getAcademicYear())
                        && existing.getSemester().equals(
                        slot.getSemester())
        );
    }
}

