package com.college.academic.strategy;

import com.college.academic.entity.TimetableSlot;
import com.college.academic.repository.TimetableSlotRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RoomClashRule implements ClashRule {

    private final TimetableSlotRepository timetableSlotRepository;

    public RoomClashRule(
            TimetableSlotRepository timetableSlotRepository) {
        this.timetableSlotRepository = timetableSlotRepository;
    }

    @Override
    public boolean hasClash(TimetableSlot slot, Long excludeSlotId) {

        List<TimetableSlot> roomSlots =
                timetableSlotRepository.findByRoomId(slot.getRoomId());

        return roomSlots.stream().anyMatch(existing ->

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
