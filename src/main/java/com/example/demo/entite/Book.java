package com.example.demo.entite;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String summary;
    private LocalDate publicationDate;

    @ManyToOne
    @JoinColumn(name = "authorId")
    private Author author;
}
