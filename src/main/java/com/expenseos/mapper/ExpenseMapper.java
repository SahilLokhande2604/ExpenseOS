package com.expenseos.mapper;

import com.expenseos.dto.request.expense.CreateExpenseRequest;
import com.expenseos.dto.response.expense.ExpenseResponse;
import com.expenseos.entity.*;

import java.util.List;
import java.util.Map;

public interface ExpenseMapper {

    Expense toExpense(
            CreateExpenseRequest request,
            FinancialContext context,
            AppUser payer,
            AppUser createdBy,
            Category category
    );

    ExpenseResponse toExpenseResponse(
            Expense expense,
            List<ExpenseShare> shares,
            Map<String, String> aliasNames
    );

}