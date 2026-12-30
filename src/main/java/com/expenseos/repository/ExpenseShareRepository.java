package com.expenseos.repository;

import com.expenseos.entity.Expense;
import com.expenseos.entity.ExpenseShare;
import com.expenseos.entity.ExpenseShareId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExpenseShareRepository
        extends JpaRepository<ExpenseShare, ExpenseShareId> {

    List<ExpenseShare> findByExpense(Expense expense);

}