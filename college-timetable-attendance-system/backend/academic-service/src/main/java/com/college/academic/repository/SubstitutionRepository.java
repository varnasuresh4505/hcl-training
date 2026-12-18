package com.college.academic.repository;

import com.college.academic.entity.Substitution;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface SubstitutionRepository
        extends JpaRepository<Substitution, Long> {

    List<Substitution> findBySlotId(Long slotId);

    List<Substitution> findBySubstitutionDate(LocalDate substitutionDate);

    boolean existsBySlotIdAndSubstitutionDate(
            Long slotId,
            LocalDate substitutionDate
    );
}
