package com.expenseos.repository;

import com.expenseos.entity.Expense;
import com.expenseos.entity.FinancialContext;
import com.expenseos.enums.ExpenseStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ExpenseRepository
        extends JpaRepository<Expense, String> {

    List<Expense> findByContextAndExpenseStatusOrderByExpenseDateDescCreatedAtDesc(
            FinancialContext context,
            ExpenseStatus status
    );

    Optional<Expense> findByExpenseIdAndExpenseStatus(
            String expenseId,
            ExpenseStatus expenseStatus);

    List<Expense> findAllByContextContextIdAndExpenseStatusOrderByExpenseDateDescCreatedAtDesc(
            String contextId,
            ExpenseStatus expenseStatus
    );

}