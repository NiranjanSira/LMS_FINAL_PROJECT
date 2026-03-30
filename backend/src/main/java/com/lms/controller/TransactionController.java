package com.lms.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.lms.service.TransactionService;
import com.lms.model.Transaction;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin
public class TransactionController {

    @Autowired
    private TransactionService service;

    @PostMapping("/issue")
    public Transaction issue(@RequestParam Long bookId, @RequestParam Long memberId) {
        return service.issue(bookId, memberId);
    }

    @PostMapping("/return")
    public Transaction returnBook(@RequestParam Long transactionId) {
        return service.returnBook(transactionId);
    }

    @GetMapping("/active")
    public List<Transaction> active() {
        return service.activeIssues();
    }

    @GetMapping("/completed")
    public List<Transaction> completed() {
        return service.completed();
    }
}
