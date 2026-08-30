package com.example.demo.mapper;

import com.example.demo.dto.EmployeeDTO;
import com.example.demo.entite.Employee;
import com.example.demo.enumération.Role;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {

    public EmployeeDTO toDto(Employee entity) {
        if (entity == null) return null;
        EmployeeDTO dto = new EmployeeDTO();

        // Champs hérités de User
        dto.setId(entity.getId());
        dto.setNom(entity.getNom());
        dto.setPrenom(entity.getPrenom());
        dto.setEmail(entity.getEmail());
        dto.setMatricule(entity.getMatricule());
        dto.setPasswordProvisoire(entity.getPasswordProvisoire());
        if(entity.getRole() != null) dto.setRole(entity.getRole().name());

        // Champs spécifiques Employee
        dto.setDateNaissance(entity.getDateNaissance());
        dto.setPoste(entity.getPoste());
        dto.setTelephone(entity.getTelephone());
        dto.setSalaireBase(entity.getSalaireBase());

        return dto;
    }

    public Employee toEntity(EmployeeDTO dto) {
        if (dto == null) return null;
        Employee entity = new Employee();

        // Champs hérités de User
        entity.setId(dto.getId());
        entity.setNom(dto.getNom());
        entity.setPrenom(dto.getPrenom());
        entity.setEmail(dto.getEmail());
        entity.setMatricule(dto.getMatricule());
        entity.setPassword(dto.getPassword());
        entity.setPasswordProvisoire(dto.getPasswordProvisoire());

        // On convertit le String en Enum Role
        if (dto.getRole() != null) {
            entity.setRole(Role.valueOf(dto.getRole()));
        }

        // Champs spécifiques Employee
        entity.setDateNaissance(dto.getDateNaissance());
        entity.setPoste(dto.getPoste());
        entity.setTelephone(dto.getTelephone());
        entity.setSalaireBase(dto.getSalaireBase());

        return entity;
    }
}