package com.example.demo.service;

import com.example.demo.entite.Book;
import com.example.demo.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;

    public List<Book> getAllBooks() { return bookRepository.findAll(); }
    public List<Book> getBooksByAuthor(Long authorId) { return bookRepository.findByAuthorId(authorId); }
    public Book saveBook(Book book) { return bookRepository.save(book); }
}
