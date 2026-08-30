package com.example.demo.entite;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class TarifClasse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // =========================
    // TEACHER
    // =========================

    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private Teacher teacher;

    // =========================
    // CLASSE
    // =========================

    @ManyToOne
    @JoinColumn(name = "classe_id")
    private Classe classe;

    // =========================
    // TARIF HORAIRE
    // =========================

    private Double montantHeure;
}