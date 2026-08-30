package com.example.demo.dto;

import lombok.Data;

@Data
public class TimetableDTO {

    private Long id;

    private Long classeId;
    private String classeLibelle;

    private Long teacherId;
    private String teacherNom;
    private String teacherPrenom;

    private Long subjectId;
    private String subjectNom;

    private String jour;

    private String heureDebut;

    private String heureFin;
}