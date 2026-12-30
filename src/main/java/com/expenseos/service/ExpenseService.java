package com.expenseos.service;

import com.expenseos.dto.request.expense.CreateExpenseRequest;
import com.expenseos.dto.response.expense.ExpenseResponse;

public interface ExpenseService {

    ExpenseResponse createExpense(
            CreateExpenseRequest request
    );

}