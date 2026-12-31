package com.expenseos.validation.validator;

import com.expenseos.dto.request.expense.CreateExpenseRequest;
import com.expenseos.dto.request.expense.UpdateExpenseRequest;
import com.expenseos.entity.*;
import com.expenseos.enums.MembershipStatus;

public interface ExpenseValidator {

    void validateCreate(CreateExpenseRequest request,
                        FinancialContext context,
                        AppUser currentUser,
                        AppUser payer,
                        Category category);


    void validateGroupAccess(
            FinancialContext context,
            AppUser currentUser);

    void validateUpdate(
            Expense expense,
            UpdateExpenseRequest request,
            FinancialContext context,
            AppUser currentUser,
            AppUser payer,
            Category category);

    void validateDelete(
            Expense expense,
            FinancialContext context,
            AppUser currentUser);
}