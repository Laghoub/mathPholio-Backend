package com.example.demo.mapper;

import com.example.demo.dto.ParentDTO;
import com.example.demo.entite.Parent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ParentMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "students", ignore = true)
    // On force MapStruct à mapper les champs de la classe User
    @Mapping(source = "matricule", target = "matricule")
    @Mapping(source = "password", target = "password")
    @Mapping(source = "email", target = "email")
    @Mapping(source = "nom", target = "nom")
    @Mapping(source = "prenom", target = "prenom")
    Parent toEntity(ParentDTO dto);

    ParentDTO toDto(Parent parent);
}
