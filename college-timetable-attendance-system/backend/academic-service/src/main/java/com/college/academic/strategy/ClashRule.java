package com.college.academic.strategy;

import com.college.academic.entity.TimetableSlot;

public interface ClashRule {

    boolean hasClash(TimetableSlot slot, Long excludeSlotId);
}

