package com.expenseos.service;

import com.expenseos.dto.request.expense.CreateExpenseRequest;
import com.expenseos.dto.request.expense.UpdateExpenseRequest;
import com.expenseos.dto.response.expense.ExpenseResponse;

import java.util.List;

public interface ExpenseService {

    ExpenseResponse createExpense(
            CreateExpenseRequest request
    );

    ExpenseResponse getExpense(String expenseId);

    List<ExpenseResponse> getExpenses(
            String contextId
    );

    ExpenseResponse updateExpense(
            String expenseId,
            UpdateExpenseRequest request);

    void deleteExpense(String expenseId);
}