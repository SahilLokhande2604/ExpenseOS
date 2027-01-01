package com.expenseos.validation.validator;

import com.expenseos.dto.request.budget.CreateBudgetRequest;
import com.expenseos.dto.request.budget.UpdateBudgetRequest;
import com.expenseos.entity.AppUser;
import com.expenseos.entity.Budget;

public interface BudgetValidator {

    void validateCreate(
            CreateBudgetRequest request,
            AppUser currentUser
    );

    void validateUpdate(
            Budget budget,
            UpdateBudgetRequest request,
            AppUser currentUser
    );

    void validateDelete(
            Budget budget,
            AppUser currentUser
    );

}