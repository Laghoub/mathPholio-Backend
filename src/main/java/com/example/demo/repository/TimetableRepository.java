package com.example.demo.repository;

import com.example.demo.entite.Timetable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TimetableRepository
        extends JpaRepository<Timetable, Long> {

    // =========================
    // FIND BY CLASS
    // =========================

    List<Timetable> findByClasseId(Long classeId);

    // =========================
    // CHECK EXISTING SLOT
    // =========================

    Optional<Timetable>
    findByClasseIdAndJourAndHeureDebut(
            Long classeId,
            String jour,
            String heureDebut
    );

    // =========================
    // TEACHER CONFLICT
    // =========================

    boolean existsByTeacherIdAndJourAndHeureDebut(
            Long teacherId,
            String jour,
            String heureDebut
    );

    List<Timetable> findByJourAndHeureDebut(
            String jour,
            String heureDebut
    );
}