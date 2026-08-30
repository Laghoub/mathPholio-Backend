package com.example.demo.entite;

import com.example.demo.enumération.Role;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "users")
@Inheritance(strategy = InheritanceType.JOINED)
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String matricule;

    @Column(nullable = false)
    private String password;
    private String passwordProvisoire;
    private String nom;
    private String prenom;
    private String email;

    @Enumerated(EnumType.STRING)
    private Role role; // ADMIN, COMPTABLE, SURVEILLANT, PROF, PARENT, ELEVE
}