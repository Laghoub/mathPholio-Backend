package com.example.demo.dto;

import lombok.Data;

import java.util.List;

@Data
public class ParentDTO {

    private String nom;
    private String prenom;
    private String adresse;
    private String telephone;
    private String dateNaissance;
    private List<Long> studentIds;
    private String matricule;
    private String password;
    private String email;
}