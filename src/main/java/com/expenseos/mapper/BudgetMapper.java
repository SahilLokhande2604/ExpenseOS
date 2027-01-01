package com.expenseos.mapper;

import com.expenseos.dto.request.budget.CreateBudgetRequest;
import com.expenseos.dto.request.budget.UpdateBudgetRequest;
import com.expenseos.dto.response.budget.BudgetHistoryResponse;
import com.expenseos.dto.response.budget.BudgetResponse;
import com.expenseos.entity.AppUser;
import com.expenseos.entity.Budget;

public interface BudgetMapper {

    BudgetResponse toResponse(
            Budget budget
    );

    BudgetHistoryResponse toHistoryResponse(
            Budget budget
    );

    Budget toBudget(
            CreateBudgetRequest request,
            AppUser user
    );

    void updateBudget(
            Budget budget,
            UpdateBudgetRequest request
    );

}