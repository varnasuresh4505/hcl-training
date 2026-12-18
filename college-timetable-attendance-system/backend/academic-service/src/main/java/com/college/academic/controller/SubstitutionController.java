package com.college.academic.controller;

import com.college.academic.entity.Substitution;
import com.college.academic.security.JwtUserPrincipal;
import com.college.academic.service.SubstitutionService;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/substitutions")
public class SubstitutionController {

    private final SubstitutionService substitutionService;

    public SubstitutionController(
            SubstitutionService substitutionService) {
        this.substitutionService = substitutionService;
    }

    @PostMapping
    public ResponseEntity<Substitution> createSubstitution(
            @RequestBody Substitution substitution,
            @AuthenticationPrincipal JwtUserPrincipal principal) {

        substitution.setAssignedBy(principal.getUserId());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(substitutionService.createSubstitution(substitution));
    }

    @GetMapping
    public ResponseEntity<List<Substitution>> getAllSubstitutions() {
        return ResponseEntity.ok(
                substitutionService.getAllSubstitutions());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Substitution> getSubstitutionById(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                substitutionService.getSubstitutionById(id));
    }

    @GetMapping("/slot/{slotId}")
    public ResponseEntity<List<Substitution>> getSubstitutionsBySlot(
            @PathVariable Long slotId) {
        return ResponseEntity.ok(
                substitutionService.getSubstitutionsBySlot(slotId));
    }

    @GetMapping("/date/{date}")
    public ResponseEntity<List<Substitution>> getSubstitutionsByDate(
            @PathVariable
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date) {
        return ResponseEntity.ok(
                substitutionService.getSubstitutionsByDate(date));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSubstitution(
            @PathVariable Long id) {

        substitutionService.deleteSubstitution(id);
        return ResponseEntity.noContent().build();
    }
}
