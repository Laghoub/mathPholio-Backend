package com.example.demo.repository;


import com.example.demo.entite.Student;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    /**
     * Permet de récupérer tous les élèves d'une classe spécifique.
     * JPA comprend tout seul qu'il doit chercher l'ID dans l'entité "Classe"
     * liée à l'élève.
     */
    List<Student> findAll();

    /**
     * Optionnel : Pour ta barre de recherche par nom
     */
    List<Student> findByNomContainingIgnoreCase(String nom);

    /**
     * Optionnel : Pour vérifier si un matricule existe déjà
     */
    boolean existsByNomAndPrenom(String nom, String prenom);

    // Recherche multicritère insensible à la casse
    List<Student> findByNomContainingIgnoreCaseOrPrenomContainingIgnoreCase(String nom, String prenom);
}