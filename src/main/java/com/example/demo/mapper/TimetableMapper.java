package com.example.demo.mapper;

import com.example.demo.dto.TimetableDTO;
import com.example.demo.entite.Timetable;
import org.springframework.stereotype.Component;

@Component
public class TimetableMapper {

    public TimetableDTO toDTO(Timetable entity) {

        TimetableDTO dto = new TimetableDTO();

        dto.setId(entity.getId());

        // CLASS

        dto.setClasseId(
                entity.getClasse().getId()
        );

        dto.setClasseLibelle(
                entity.getClasse().getLibelle()
        );

        // TEACHER

        dto.setTeacherId(
                entity.getTeacher().getId()
        );

        dto.setTeacherNom(
                entity.getTeacher().getNom()
        );

        dto.setTeacherPrenom(
                entity.getTeacher().getPrenom()
        );

        // SUBJECT

        dto.setSubjectId(
                entity.getSubject().getId()
        );

        dto.setSubjectNom(
                entity.getSubject().getNom()
        );

        // SCHEDULE

        dto.setJour(entity.getJour());

        dto.setHeureDebut(
                entity.getHeureDebut()
        );

        dto.setHeureFin(
                entity.getHeureFin()
        );

        return dto;
    }
}