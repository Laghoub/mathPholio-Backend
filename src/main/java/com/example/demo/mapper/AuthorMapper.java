package com.example.demo.mapper;

import com.example.demo.dto.AuthorDTO;
import com.example.demo.entite.Author;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AuthorMapper{
    AuthorDTO toDTO(Author author);
    Author toEntity(AuthorDTO authorDTO);
}