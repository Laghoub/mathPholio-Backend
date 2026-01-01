package com.example.demo.service;

import com.example.demo.entite.Author;
import com.example.demo.exception.BadRequestException;
import com.example.demo.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {
    @Autowired
    private AuthorRepository authorRepository;

    public List<Author> getAllAuthors() { return authorRepository.findAll(); }
    public Author saveAuthor(Author author) {
        if (author.getName() == null) {
    throw new BadRequestException("Name Author is required");
        } else {
            return authorRepository.save(author);
        }

    }
}
