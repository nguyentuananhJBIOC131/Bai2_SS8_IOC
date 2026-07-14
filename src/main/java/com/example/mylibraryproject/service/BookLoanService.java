package com.example.mylibraryproject.service;

import com.example.mylibraryproject.dto.BookLoanDTO;
import com.example.mylibraryproject.entity.BookLoan;
import com.example.mylibraryproject.repository.BookLoanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookLoanService {

    @Autowired
    private BookLoanRepository loanRepository;

    // Lấy toàn bộ danh sách mượn sách
    public List<BookLoan> getAllLoans() {
        return loanRepository.findAll();
    }

    // Tạo mới một lượt mượn sách
    public BookLoan createLoan(BookLoanDTO dto) {
        BookLoan loan = new BookLoan();
        loan.setBookId(dto.getBookId());
        loan.setBorrowerName(dto.getBorrowerName());
        loan.setLoanDate(dto.getLoanDate() != null ? dto.getLoanDate() : java.time.LocalDate.now());
        loan.setReturnDate(dto.getReturnDate());
        loan.setStatus(dto.getStatus() != null ? dto.getStatus() : "BORROWED");

        return loanRepository.save(loan);
    }
}