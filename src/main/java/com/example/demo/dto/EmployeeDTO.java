package com.example.demo.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class EmployeeDTO {
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String matricule;
    private String password;
    private String passwordProvisoire;

    // Champs spécifiques Employee
    private LocalDate dateNaissance;
    private String poste;
    private String telephone;
    private Double salaireBase;
    private String role; // Pourra être fixé à "ADMIN", "COMPTABLE", etc.

    // Getters et Setters
}