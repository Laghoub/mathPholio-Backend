package com.example.demo.dto;

import com.example.demo.enumération.AttendanceStatus;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TeacherAttendanceDTO {

    private Long id;

    private Long teacherId;

    private String teacherNom;

    private String teacherPrenom;

    private LocalDate date;

    private String creneau;

    private AttendanceStatus statut;

    private Integer retardMinutes;

    private String motif;
}