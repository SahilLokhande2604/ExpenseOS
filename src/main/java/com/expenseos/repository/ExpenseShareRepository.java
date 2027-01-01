package com.expenseos.repository;

import com.expenseos.entity.Expense;
import com.expenseos.entity.ExpenseShare;
import com.expenseos.entity.ExpenseShareId;
import com.expenseos.enums.ExpenseShareStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExpenseShareRepository
        extends JpaRepository<ExpenseShare, ExpenseShareId> {

    List<ExpenseShare> findByExpenseAndShareStatus(
            Expense expense,
            ExpenseShareStatus status
    );
    List<ExpenseShare> findByExpense_ExpenseId(String expenseId);

    List<ExpenseShare> findByExpenseInAndShareStatus(
            List<Expense> expenses,
            ExpenseShareStatus status
    );

    List<ExpenseShare> findByExpense(
            Expense expense);

    List<ExpenseShare> findAllByExpenseAndShareStatus(
            Expense expense,
            ExpenseShareStatus shareStatus
    );

    void deleteAllByExpense(Expense expense);
}