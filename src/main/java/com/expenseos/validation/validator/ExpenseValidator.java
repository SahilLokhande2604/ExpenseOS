package com.expenseos.validation.validator;

import com.expenseos.dto.request.expense.CreateExpenseRequest;
import com.expenseos.entity.AppUser;
import com.expenseos.entity.Category;
import com.expenseos.entity.FinancialContext;

public interface ExpenseValidator {

    void validateCreate(CreateExpenseRequest request,
                        FinancialContext context,
                        AppUser currentUser,
                        AppUser payer,
                        Category category);

}