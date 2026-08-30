package com.example.demo.mapper;

import com.example.demo.dto.ClasseDTO;
import com.example.demo.entite.Classe;
import org.springframework.stereotype.Component;

@Component
public class ClasseMapper {

    /**
     * Convertit une Entité JPA en DTO pour le Front-end
     */
    public ClasseDTO toDTO(Classe entity) {
        if (entity == null) return null;

        ClasseDTO dto = new ClasseDTO();
        dto.setId(entity.getId());
        dto.setLibelle(entity.getLibelle());
        dto.setNiveau(entity.getNiveau());
        dto.setTarif(entity.getTarif());
        return dto;
    }

    /**
     * Convertit un DTO en Entité pour la Base de données
     */
    public Classe toEntity(ClasseDTO dto) {
        if (dto == null) return null;

        Classe entity = new Classe();
        entity.setId(dto.getId());
        entity.setLibelle(dto.getLibelle());
        entity.setNiveau(dto.getNiveau());
        entity.setTarif(dto.getTarif());
        return entity;
    }
}