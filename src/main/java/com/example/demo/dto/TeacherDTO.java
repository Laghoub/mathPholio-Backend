package com.example.demo.dto;

import com.example.demo.entite.Classe;
import com.example.demo.enumération.RemunerationType;
import lombok.Data;

import java.util.List;

@Data
public class TeacherDTO {

    private Long id;

    private String nom;

    private String prenom;

    private String email;

    private String password;

    private String matricule;

    private String telephone;

    // =========================
    // MATIERE
    // =========================

    private Long specialiteId;

    private String specialiteNom;

    // =========================
    // REMUNERATION
    // =========================

    private RemunerationType typeRemuneration;

    // Salaire fixe mensuel
    private Double salaireMensuel;

    // Tarif par classe / heure
    private List<TarifClasseDTO> grilleTarifaire;

    // =========================
    // CLASSES
    // =========================

    private List<Classe> classes;

    private List<Long> classeIds;
}