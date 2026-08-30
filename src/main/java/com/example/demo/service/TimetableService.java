package com.example.demo.service;

import com.example.demo.dto.TimetableDTO;
import com.example.demo.entite.*;
import com.example.demo.mapper.TimetableMapper;
import com.example.demo.repository.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TimetableService {

    private final TimetableRepository timetableRepository;

    private final ClasseRepository classeRepository;

    private final TeacherRepository teacherRepository;

    private final SubjectRepository subjectRepository;

    private final TimetableMapper mapper;

    // =========================
    // SAVE TIMETABLE
    // =========================

    @Transactional
    public void saveTimetable(
            List<TimetableDTO> dtos
    ) {

        for (TimetableDTO dto : dtos) {

            // =========================
            // CHECK EXISTING SLOT
            // =========================

            Optional<Timetable> existing =
                    timetableRepository
                            .findByClasseIdAndJourAndHeureDebut(
                                    dto.getClasseId(),
                                    dto.getJour(),
                                    dto.getHeureDebut()
                            );

            Timetable entity;

            // =========================
            // UPDATE
            // =========================

            if (existing.isPresent()) {

                entity = existing.get();

                // IMPORTANT :
                // si on change d'enseignant
                // vérifier conflit

                if (!entity.getTeacher().getId()
                        .equals(dto.getTeacherId())) {

                    boolean teacherBusy =
                            timetableRepository
                                    .existsByTeacherIdAndJourAndHeureDebut(
                                            dto.getTeacherId(),
                                            dto.getJour(),
                                            dto.getHeureDebut()
                                    );

                    if (teacherBusy) {

                        throw new RuntimeException(
                                "Conflit : enseignant déjà occupé"
                        );
                    }
                }

            }

            // =========================
            // CREATE
            // =========================

            else {

                boolean teacherBusy =
                        timetableRepository
                                .existsByTeacherIdAndJourAndHeureDebut(
                                        dto.getTeacherId(),
                                        dto.getJour(),
                                        dto.getHeureDebut()
                                );

                if (teacherBusy) {

                    throw new RuntimeException(
                            "Conflit : enseignant déjà occupé"
                    );
                }

                entity = new Timetable();
            }

            // =========================
            // FETCH ENTITIES
            // =========================

            Classe classe = classeRepository
                    .findById(dto.getClasseId())
                    .orElseThrow();

            Teacher teacher = teacherRepository
                    .findById(dto.getTeacherId())
                    .orElseThrow();

            Subject subject = subjectRepository
                    .findById(dto.getSubjectId())
                    .orElseThrow();

            // =========================
            // SET DATA
            // =========================

            entity.setClasse(classe);

            entity.setTeacher(teacher);

            entity.setSubject(subject);

            entity.setJour(dto.getJour());

            entity.setHeureDebut(
                    dto.getHeureDebut()
            );

            entity.setHeureFin(
                    dto.getHeureFin()
            );

            timetableRepository.save(entity);
        }
    }

    // =========================
    // GET BY CLASS
    // =========================

    @Transactional
    public List<TimetableDTO>
    getByClasse(Long classeId) {

        return timetableRepository
                .findByClasseId(classeId)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }
}