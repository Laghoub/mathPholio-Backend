package com.example.demo.dto;

import lombok.Data;

@Data
public class ClasseDTO {
    private Long id;
    private String libelle;
    private String niveau;
    private Long tarif;

    // Constructeurs
    public ClasseDTO() {
    }

    public ClasseDTO(Long id, String libelle, String niveau, Long tarif) {
        this.id = id;
        this.libelle = libelle;
        this.niveau = niveau;
        this.tarif = tarif;
    }

}