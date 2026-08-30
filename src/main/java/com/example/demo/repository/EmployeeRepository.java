package com.example.demo.repository;

import com.example.demo.entite.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    /**
     * Recherche un employé par son matricule (hérité de User)
     */
    Optional<Employee> findByMatricule(String matricule);

    /**
     * Recherche par email (hérité de User)
     */
    Optional<Employee> findByEmail(String email);

    /**
     * Filtre les employés par poste (champ spécifique à Employee)
     */
    List<Employee> findByPoste(String poste);

    /**
     * Vérifie si un matricule existe déjà en base
     */
    boolean existsByMatricule(String matricule);
}
