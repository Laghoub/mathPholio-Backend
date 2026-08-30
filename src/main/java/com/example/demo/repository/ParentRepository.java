package com.example.demo.repository;

import com.example.demo.entite.Parent;
import com.example.demo.entite.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ParentRepository extends JpaRepository<Parent, Long> {
    List<Parent> findAll();}
