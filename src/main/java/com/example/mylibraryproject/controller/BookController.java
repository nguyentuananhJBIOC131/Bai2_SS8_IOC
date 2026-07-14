package com.example.mylibraryproject.controller;

import com.example.mylibraryproject.dto.BookCreateDTO;
import com.example.mylibraryproject.entity.Book;
import com.example.mylibraryproject.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping
    public ResponseEntity<Book> createBook(@ModelAttribute BookCreateDTO dto) {
        Book createdBook = bookService.createBook(dto);
        return new ResponseEntity<>(createdBook, HttpStatus.CREATED);
    }
}