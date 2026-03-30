package com.lms.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.lms.repository.BookRepository;
import com.lms.model.Book;
import java.util.List;

@Service
public class BookService {
    @Autowired
    private BookRepository repo;

    public List<Book> getAll() { return repo.findAll(); }
    public List<Book> getAvailable() { return repo.findByStatus("AVAILABLE"); }
    public Book save(Book b) { return repo.save(b); }
    public Book get(Long id) { return repo.findById(id).orElse(null); }
}
