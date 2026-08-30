package com.example.demo.mapper;

import com.example.demo.dto.SubjectDTO;
import com.example.demo.entite.Subject;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SubjectMapper {

    Subject toEntity(SubjectDTO dto);

    SubjectDTO toDto(Subject sub);

}
