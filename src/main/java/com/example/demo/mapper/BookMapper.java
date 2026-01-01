package com.example.demo.mapper;

import com.example.demo.dto.BookDto;
import com.example.demo.entite.Book;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookMapper {
    BookDto toDTO(Book book);
    Book toEntity(BookDto bookDTO);
}
