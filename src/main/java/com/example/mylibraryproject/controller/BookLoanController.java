package com.example.mylibraryproject.controller;

import com.example.mylibraryproject.dto.BookLoanDTO;
import com.example.mylibraryproject.entity.BookLoan;
import com.example.mylibraryproject.service.BookLoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class BookLoanController {

    @Autowired
    private BookLoanService loanService;

    @GetMapping
    public ResponseEntity<List<BookLoan>> getAllLoans() {
        return ResponseEntity.ok(loanService.getAllLoans());
    }

    @PostMapping
    public ResponseEntity<BookLoan> createLoan(@RequestBody BookLoanDTO dto) {
        BookLoan createdLoan = loanService.createLoan(dto);
        return new ResponseEntity<>(createdLoan, HttpStatus.CREATED);
    }
}