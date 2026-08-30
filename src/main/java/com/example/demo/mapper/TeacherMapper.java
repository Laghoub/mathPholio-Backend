package com.example.demo.mapper;

import com.example.demo.dto.TarifClasseDTO;
import com.example.demo.dto.TeacherDTO;
import com.example.demo.entite.Classe;
import com.example.demo.entite.TarifClasse;
import com.example.demo.entite.Teacher;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.stream.Collectors;

@Component
public class TeacherMapper {

    public Teacher toEntity(TeacherDTO dto) {

        if (dto == null) return null;

        Teacher teacher = new Teacher();

        teacher.setId(dto.getId());

        teacher.setNom(dto.getNom());

        teacher.setPrenom(dto.getPrenom());

        teacher.setEmail(dto.getEmail());

        teacher.setTelephone(dto.getTelephone());

        teacher.setMatricule(dto.getMatricule());

        teacher.setTypeRemuneration(dto.getTypeRemuneration());

        teacher.setSalaireMensuel(dto.getSalaireMensuel());

        teacher.setPasswordProvisoire(dto.getPassword());

        teacher.setPassword(dto.getPassword());

        return teacher;
    }

    public TeacherDTO toDto(Teacher entity) {

        if (entity == null) return null;

        TeacherDTO dto = new TeacherDTO();

        dto.setId(entity.getId());

        dto.setNom(entity.getNom());

        dto.setPrenom(entity.getPrenom());

        dto.setEmail(entity.getEmail());

        dto.setTelephone(entity.getTelephone());

        dto.setMatricule(entity.getMatricule());

        dto.setPassword(entity.getPasswordProvisoire());

        dto.setTypeRemuneration(entity.getTypeRemuneration());

        dto.setSalaireMensuel(entity.getSalaireMensuel());

        // =========================
        // SPECIALITE
        // =========================

        if (entity.getSpecialite() != null) {

            dto.setSpecialiteId(entity.getSpecialite().getId());

            dto.setSpecialiteNom(entity.getSpecialite().getNom());
        }

        // =========================
        // CLASSES
        // =========================

        if (entity.getClasses() != null && !entity.getClasses().isEmpty()) {

            dto.setClasses(entity.getClasses());

            dto.setClasseIds(
                    entity.getClasses()
                            .stream()
                            .map(Classe::getId)
                            .collect(Collectors.toList())
            );

        } else {

            dto.setClasses(new ArrayList<>());

            dto.setClasseIds(new ArrayList<>());
        }

        // =========================
        // TARIFS
        // =========================

        if (entity.getGrilleTarifaire() != null) {

            dto.setGrilleTarifaire(

                    entity.getGrilleTarifaire()
                            .stream()
                            .map(this::toTarifDto)
                            .collect(Collectors.toList())
            );
        }

        return dto;
    }

    // =========================
    // TARIF DTO
    // =========================

    private TarifClasseDTO toTarifDto(TarifClasse tarif) {

        TarifClasseDTO dto = new TarifClasseDTO();

        dto.setClasseId(tarif.getClasse().getId());

        dto.setClasseLibelle(tarif.getClasse().getLibelle());

        dto.setMontantHeure(tarif.getMontantHeure());

        return dto;
    }
}