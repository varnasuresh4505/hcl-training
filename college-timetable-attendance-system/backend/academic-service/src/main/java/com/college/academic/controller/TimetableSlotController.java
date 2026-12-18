package com.college.academic.controller;

import com.college.academic.entity.TimetableSlot;
import com.college.academic.service.TimetableSlotService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/timetable-slots")
public class TimetableSlotController {

    private final TimetableSlotService timetableSlotService;

    public TimetableSlotController(
            TimetableSlotService timetableSlotService) {
        this.timetableSlotService = timetableSlotService;
    }

    @PostMapping
    public ResponseEntity<TimetableSlot> createSlot(
            @RequestBody TimetableSlot slot) {
        TimetableSlot savedSlot =
                timetableSlotService.createSlot(slot);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedSlot);
    }

    @GetMapping
    public ResponseEntity<List<TimetableSlot>> getAllSlots() {
        return ResponseEntity.ok(
                timetableSlotService.getAllSlots());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TimetableSlot> getSlotById(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                timetableSlotService.getSlotById(id));
    }

    @GetMapping("/section/{sectionId}")
    public ResponseEntity<List<TimetableSlot>> getSlotsBySection(
            @PathVariable Long sectionId) {
        return ResponseEntity.ok(
                timetableSlotService.getSlotsBySection(sectionId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TimetableSlot> updateSlot(
            @PathVariable Long id,
            @RequestBody TimetableSlot slot) {
        return ResponseEntity.ok(
                timetableSlotService.updateSlot(id, slot));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSlot(
            @PathVariable Long id) {
        timetableSlotService.deleteSlot(id);
        return ResponseEntity.noContent().build();
    }
}
