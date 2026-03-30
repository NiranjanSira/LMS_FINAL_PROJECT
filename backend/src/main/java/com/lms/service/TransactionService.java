package com.lms.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.lms.repository.TransactionRepository;
import com.lms.repository.BookRepository;
import com.lms.repository.MembershipRepository;
import com.lms.model.Transaction;
import com.lms.model.Book;
import com.lms.model.Membership;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository repo;

    @Autowired
    private BookRepository bookRepo;

    @Autowired
    private MembershipRepository memberRepo;

    public Transaction issue(Long bookId, Long memberId) {
        Book b = bookRepo.findById(bookId).orElseThrow();
        if (!"AVAILABLE".equals(b.getStatus())) {
            throw new RuntimeException("Book not available");
        }
        Transaction t = new Transaction();
        t.setBookId(bookId);
        t.setMembershipId(memberId);
        t.setIssueDate(LocalDate.now());
        t.setReturnDate(LocalDate.now().plusDays(15));
        t.setFine(0.0);

        b.setStatus("ISSUED");
        bookRepo.save(b);

        return repo.save(t);
    }

    public Transaction returnBook(Long transactionId) {
        Transaction t = repo.findById(transactionId).orElseThrow();
        LocalDate today = LocalDate.now();
        t.setActualReturnDate(today);

        double fine = 0.0;
        if (today.isAfter(t.getReturnDate())) {
            long days = ChronoUnit.DAYS.between(t.getReturnDate(), today);
            fine = days * 10.0;
        }
        t.setFine(fine);

        Book b = bookRepo.findById(t.getBookId()).orElseThrow();
        b.setStatus("AVAILABLE");
        bookRepo.save(b);

        Membership m = memberRepo.findById(t.getMembershipId()).orElseThrow();
        m.setFinePending((m.getFinePending() == null ? 0.0 : m.getFinePending()) + fine);
        memberRepo.save(m);

        return repo.save(t);
    }

    public List<Transaction> activeIssues() {
        return repo.findByActualReturnDateIsNull();
    }

    public List<Transaction> completed() {
        return repo.findByActualReturnDateIsNotNull();
    }
}
