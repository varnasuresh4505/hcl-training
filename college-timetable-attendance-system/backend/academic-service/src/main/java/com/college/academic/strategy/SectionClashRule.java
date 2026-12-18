package com.college.academic.strategy;

import com.college.academic.entity.TimetableSlot;
import com.college.academic.repository.TimetableSlotRepository;
import org.springframework.stereotype.Component;

@Component
public class SectionClashRule implements ClashRule {

    private final TimetableSlotRepository timetableSlotRepository;

    public SectionClashRule(
            TimetableSlotRepository timetableSlotRepository) {
        this.timetableSlotRepository = timetableSlotRepository;
    }

    @Override
    public boolean hasClash(TimetableSlot slot, Long excludeSlotId) {

        return timetableSlotRepository
                .existsBySectionIdAndDayOfWeekAndPeriodNumberAndAcademicYearAndSemesterAndSlotIdNot(
                        slot.getSectionId(),
                        slot.getDayOfWeek(),
                        slot.getPeriodNumber(),
                        slot.getAcademicYear(),
                        slot.getSemester(),
                        excludeSlotId == null ? -1L : excludeSlotId
                );
    }
}

