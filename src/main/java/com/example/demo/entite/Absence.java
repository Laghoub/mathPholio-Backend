package com.example.demo.entite;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class Absence {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime dateHeure;
    private String motif;
    private boolean justifiee = false;

    @ManyToOne
    private User concerne; // L'élève ou le prof absent

    @ManyToOne
    private User enregistrePar; // Le surveillant qui a fait la saisie
}
