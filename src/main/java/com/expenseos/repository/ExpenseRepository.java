package com.expenseos.repository;

import com.expenseos.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ExpenseRepository
        extends JpaRepository<Expense, String> {

    Optional<Expense> findByExpenseId(
            String expenseId
    );

    List<Expense> findByContext_ContextIdOrderByExpenseDateDescCreatedAtDesc(
            String contextId
    );

}