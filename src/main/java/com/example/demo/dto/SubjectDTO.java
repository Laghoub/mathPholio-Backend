package com.example.demo.dto;

import lombok.Data;

@Data
public class SubjectDTO {

    private Long id;
    private String nom;

    public SubjectDTO(Long id, String nom) {
        this.id = id;
        this.nom = nom;
    }
}
