package com.example.demo.mapper;

import com.example.demo.dto.TeacherAttendanceDTO;
import com.example.demo.entite.TeacherAttendance;
import org.springframework.stereotype.Component;

@Component
public class TeacherAttendanceMapper {

    public TeacherAttendanceDTO toDto(TeacherAttendance entity) {

        TeacherAttendanceDTO dto = new TeacherAttendanceDTO();

        dto.setId(entity.getId());

        dto.setTeacherId(entity.getTeacher().getId());

        dto.setTeacherNom(entity.getTeacher().getNom());

        dto.setTeacherPrenom(entity.getTeacher().getPrenom());

        dto.setDate(entity.getDate());

        dto.setCreneau(entity.getCreneau());

        dto.setStatut(entity.getStatut());

        dto.setRetardMinutes(entity.getRetardMinutes());

        dto.setMotif(entity.getMotif());

        return dto;
    }
}