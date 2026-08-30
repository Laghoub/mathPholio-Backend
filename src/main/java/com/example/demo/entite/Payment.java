package com.example.demo.entite;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Double montant;
    private LocalDate datePaiement;
    private String moisConcerne; // ex: "Octobre"

    @ManyToOne
    private Parent parent; // Qui a payé

    @ManyToOne
    private User encaissePar; // Le comptable qui a reçu l'argent
}
