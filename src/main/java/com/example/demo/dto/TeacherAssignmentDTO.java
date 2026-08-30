package com.example.demo.dto;

import lombok.Data;

@Data
public class TeacherAssignmentDTO {

    private Long teacherId;

    private String teacherNom;

    private String teacherPrenom;

    private Long subjectId;

    private String subjectNom;
}
