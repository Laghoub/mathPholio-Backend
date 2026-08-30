package com.example.demo.service;

import com.example.demo.dto.TeacherAttendanceDTO;
import com.example.demo.dto.TeacherAttendanceTeacherDTO;
import com.example.demo.entite.Teacher;
import com.example.demo.entite.TeacherAttendance;
import com.example.demo.entite.Timetable;
import com.example.demo.mapper.TeacherAttendanceMapper;
import com.example.demo.repository.TeacherAttendanceRepository;
import com.example.demo.repository.TeacherRepository;
import com.example.demo.repository.TimetableRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherAttendanceService {

    private final TeacherAttendanceRepository attendanceRepository;

    private final TeacherRepository teacherRepository;
    private final TimetableRepository timetableRepository;
    private final TeacherAttendanceMapper mapper;

    // =========================
    // SAVE ALL
    // =========================

    @Transactional
    public void saveAttendances(List<TeacherAttendanceDTO> dtos) {

        for (TeacherAttendanceDTO dto : dtos) {

            Teacher teacher = teacherRepository.findById(dto.getTeacherId())
                    .orElseThrow(() -> new RuntimeException("Enseignant introuvable"));

            TeacherAttendance attendance = TeacherAttendance.builder()

                    .teacher(teacher)

                    .date(dto.getDate())

                    .creneau(dto.getCreneau())

                    .statut(dto.getStatut())

                    .retardMinutes(dto.getRetardMinutes())

                    .motif(dto.getMotif())

                    .build();

            attendanceRepository.save(attendance);
        }
    }

    // =========================
    // GET ALL
    // =========================

    public List<TeacherAttendanceDTO> findAll() {

        return attendanceRepository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    @Transactional
    public List<TeacherAttendanceTeacherDTO>
    getTeachersForAttendance(
            String jour,
            String creneau
    ) {

        List<Timetable> timetables =
                timetableRepository
                        .findByJourAndHeureDebut(
                                jour,
                                creneau
                        );

        return timetables.stream()
                .map(t -> {

                    TeacherAttendanceTeacherDTO dto =
                            new TeacherAttendanceTeacherDTO();

                    dto.setTeacherId(
                            t.getTeacher().getId()
                    );

                    dto.setTeacherNom(
                            t.getTeacher().getNom()
                    );

                    dto.setTeacherPrenom(
                            t.getTeacher().getPrenom()
                    );

                    dto.setSubjectNom(
                            t.getSubject().getNom()
                    );

                    dto.setClasseLibelle(
                            t.getClasse().getLibelle()
                    );

                    return dto;

                })
                .toList();
    }


    public List<TeacherAttendanceDTO>
    getByTeacherAndPeriod(

            Long teacherId,

            LocalDate dateDebut,

            LocalDate dateFin
    ) {

        return attendanceRepository
                .findByTeacherIdAndDateBetween(

                        teacherId,

                        dateDebut,

                        dateFin
                )
                .stream()
                .map(mapper::toDto)
                .toList();
    }
}