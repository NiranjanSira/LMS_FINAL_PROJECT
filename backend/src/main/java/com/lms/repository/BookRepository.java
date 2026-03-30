package com.lms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.lms.model.Book;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByStatus(String status);
}
