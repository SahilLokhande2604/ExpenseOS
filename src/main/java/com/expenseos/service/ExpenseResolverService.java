package com.expenseos.service;

import com.expenseos.entity.Expense;

public interface ExpenseResolverService {

    Expense getExpense(String expenseId);

    Expense getActiveExpense(
            String expenseId);

}