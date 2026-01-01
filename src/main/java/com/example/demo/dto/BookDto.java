package com.example.demo.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class BookDto {
    private Long id;
    private String title;
    private String summary;
    private LocalDate publicationDate;
    private Long authorId;
}
