package com.lms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.lms.model.Transaction;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByActualReturnDateIsNull();
    List<Transaction> findByActualReturnDateIsNotNull();
}
