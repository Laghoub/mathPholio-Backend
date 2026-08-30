package com.example.demo.repository;

import com.example.demo.entite.TarifClasse;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherClasseTarifRepository extends JpaRepository<TarifClasse, Long> {
}