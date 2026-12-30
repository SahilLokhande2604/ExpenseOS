package com.expenseos.service.impl;

import com.expenseos.entity.Expense;
import com.expenseos.exception.expense.ExpenseNotFoundException;
import com.expenseos.repository.ExpenseRepository;
import com.expenseos.service.ExpenseResolverService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ExpenseResolverServiceImpl
        implements ExpenseResolverService {

    private final ExpenseRepository expenseRepository;

    @Override
    public Expense getExpense(String expenseId) {

        return expenseRepository
                .findById(expenseId)
                .orElseThrow(() ->
                        new ExpenseNotFoundException(
                                "Expense not found with id: " + expenseId
                        ));

    }

}