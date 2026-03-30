package com.lms.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.lms.service.BookService;
import com.lms.model.Book;
import java.util.List;

@RestController
@RequestMapping("/api/books")
@CrossOrigin
public class BookController {

    @Autowired
    private BookService service;

    @GetMapping
    public List<Book> all() { return service.getAll(); }

    @GetMapping("/available")
    public List<Book> available() { return service.getAvailable(); }

    @PostMapping
    public Book add(@RequestBody Book b) { return service.save(b); }
}
