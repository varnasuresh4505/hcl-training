package com.college.academic.repository;

import com.college.academic.entity.TimetableSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TimetableSlotRepository
        extends JpaRepository<TimetableSlot, Long> {

    List<TimetableSlot> findBySectionId(Long sectionId);

    List<TimetableSlot> findByFacultyId(Long facultyId);

    List<TimetableSlot> findByRoomId(Long roomId);

    boolean existsBySectionIdAndDayOfWeekAndPeriodNumberAndAcademicYearAndSemesterAndSlotIdNot(
            Long sectionId,
            String dayOfWeek,
            Integer periodNumber,
            String academicYear,
            Integer semester,
            Long slotId
    );
}

