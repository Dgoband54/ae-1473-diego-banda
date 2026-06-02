package com.pucetec.ae1473exam1.controller;

import java.util.List;

import com.pucetec.ae1473exam1.dto.BookRequest;
import com.pucetec.ae1473exam1.dto.BookResponse;
import com.pucetec.ae1473exam1.service.BookService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }


    @GetMapping("/example")
    public String example() {
        return "funciono";
    }

    @PostMapping
    public BookResponse create(@RequestBody BookRequest request) {
        return bookService.create(request);
    }

    @GetMapping
    public List<BookResponse> findAll() {
        return bookService.findAll();
    }
}
