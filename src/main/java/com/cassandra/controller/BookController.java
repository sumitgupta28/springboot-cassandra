package com.cassandra.controller;

import com.cassandra.entity.Book;
import com.cassandra.repository.BookRepository;
import com.cassandra.request.CreateBookRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@RestController
@RequestMapping("/book")
public class BookController {

    private final BookRepository bookRepository;

    @GetMapping
    public ResponseEntity<List<Book>> getBooks() {
        List<Book> bookList = bookRepository.findAll();
        return ResponseEntity.status(200).body(bookList);
    }

    @PostMapping
    public ResponseEntity<Book> createBook(@RequestBody CreateBookRequest bookRequest) {
        Book book = getBookEntityFromBookRequest(bookRequest);
        book = bookRepository.save(book);
        return ResponseEntity.status(201).body(book);
    }

    private static Book getBookEntityFromBookRequest(CreateBookRequest bookRequest) {
        Book book = new Book();
        book.setId(UUID.randomUUID());
        book.setTitle(bookRequest.getTitle());
        book.setDescription(bookRequest.getDescription());
        book.setAuthor(bookRequest.getAuthor());
        book.setYear(bookRequest.getYear());
        book.setDateCreated(LocalDateTime.now());
        return book;
    }
}
