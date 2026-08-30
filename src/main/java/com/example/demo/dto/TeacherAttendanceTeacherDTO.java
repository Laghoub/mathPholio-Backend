package com.example.demo.dto;

import lombok.Data;

@Data
public class TeacherAttendanceTeacherDTO {

    private Long teacherId;

    private String teacherNom;

    private String teacherPrenom;

    private String subjectNom;

    private String classeLibelle;
}