package com.example.demo.entite;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
public class Student extends User {

    @JsonProperty("dateNaiss") // Dit à Spring : "Reçois 'dateNaiss' du JSON et mets-le ici"
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateNaissance;

    @ManyToOne(fetch = FetchType.LAZY, optional = true) // Le parent peut être null au début
    @JoinColumn(name = "parent_id", nullable = true)
    private Parent parent;

    @ManyToOne
    @JoinColumn(name = "classe_id")
    private Classe classe;
}
