package com.example.demo.controller;

import com.example.demo.dto.BookDto;
import com.example.demo.mapper.BookMapper;
import com.example.demo.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/books")
public class BookController {
    @Autowired
    private BookService bookService;
    @Autowired
    private BookMapper bookMapper;

    @GetMapping
    public List<BookDto> getAllBooks() {
        return bookService.getAllBooks()
                .stream()
                .map(bookMapper::toDTO)
                .collect(Collectors.toList());
    }

    @PostMapping
    public BookDto createBook(@RequestBody BookDto bookDTO) {
        return bookMapper.toDTO(bookService.saveBook(bookMapper.toEntity(bookDTO)));
    }
}