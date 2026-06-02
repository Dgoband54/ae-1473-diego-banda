package com.pucetec.ae1473exam1.service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import com.pucetec.ae1473exam1.dto.BookRequest;
import com.pucetec.ae1473exam1.dto.BookResponse;
import com.pucetec.ae1473exam1.entity.Book;
import com.pucetec.ae1473exam1.repository.BookRepository;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public BookResponse create(BookRequest request) {
        Book book = new Book();
        book.setTitle(capitalize(request.getTitle().trim()));
        book.setAuthor(capitalize(request.getAuthor().trim()));
        book.setPriceUsd(request.getPriceUsd());
        Book saved = bookRepository.save(book);
        return toResponse(saved);
    }

    public List<BookResponse> findAll() {
        return bookRepository.findAll().stream()
                .map(this::toResponse)
                .sorted((a, b) -> a.getTitle().compareToIgnoreCase(b.getTitle()))
                .collect(Collectors.toList());
    }

    private BookResponse toResponse(Book book) {
        BookResponse response = new BookResponse();
        response.setId(book.getId());
        response.setTitle(book.getTitle());
        response.setAuthor(book.getAuthor());
        response.setSlug(book.getTitle().toLowerCase().replace(" ", "-"));
        response.setPriceUsd(book.getPriceUsd());
        response.setFinalPrice(book.getPriceUsd() * 1.12);
        return response;
    }

    private String capitalize(String text) {
        return Arrays.stream(text.split("\\s+"))
                .filter(word -> !word.isEmpty())
                .map(word -> word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase())
                .collect(Collectors.joining(" "));
    }
}
