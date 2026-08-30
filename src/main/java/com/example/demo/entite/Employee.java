package com.example.demo.entite;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "employees")
public class Employee extends User {

    private LocalDate dateNaissance;

    @Column(nullable = false)
    private String poste; // Le choix du menu déroulant

    private String telephone;

    private Double salaireBase; // En DA

}