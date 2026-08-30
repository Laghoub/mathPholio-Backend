package com.example.demo.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class StudentDTO {
    private String nom;
    private String prenom;
    private LocalDate dateNaissance;
    private Long classeId; // On reçoit juste l'ID
}
