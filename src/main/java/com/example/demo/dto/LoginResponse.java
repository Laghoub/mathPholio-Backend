package com.example.demo.dto;

import lombok.Data;

@Data
public class LoginResponse {
    private String token;
    private String matricule;
    private String role;
    private String nom;
    private String prenom;
}