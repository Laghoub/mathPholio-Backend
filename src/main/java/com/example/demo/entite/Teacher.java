package com.example.demo.entite;

import com.example.demo.enumération.RemunerationType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
public class Teacher extends User {

    private String telephone;

    // =========================
    // REMUNERATION
    // =========================

    @Enumerated(EnumType.STRING)
    private RemunerationType typeRemuneration;

    // SALAIRE FIXE
    private Double salaireMensuel;

    // =========================
    // SPECIALITE
    // =========================

    @ManyToOne
    @JoinColumn(name = "subject_id")
    private Subject specialite;

    // =========================
    // CLASSES
    // =========================

    @ManyToMany
    @JoinTable(
            name = "teacher_classes",
            joinColumns = @JoinColumn(name = "teacher_id"),
            inverseJoinColumns = @JoinColumn(name = "classe_id")
    )
    private List<Classe> classes = new ArrayList<>();

    // =========================
    // TARIFS PAR CLASSE
    // =========================

    @OneToMany(mappedBy = "teacher",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<TarifClasse> grilleTarifaire = new ArrayList<>();
}