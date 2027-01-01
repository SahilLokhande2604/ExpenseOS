package com.expenseos.service;

import com.expenseos.dto.request.budget.CreateBudgetRequest;
import com.expenseos.dto.request.budget.UpdateBudgetRequest;
import com.expenseos.dto.response.budget.BudgetHistoryResponse;
import com.expenseos.dto.response.budget.BudgetResponse;
import com.expenseos.dto.response.budget.BudgetSummaryResponse;

import java.util.List;

public interface BudgetService {

    BudgetResponse createBudget(
            CreateBudgetRequest request
    );

    BudgetResponse getCurrentBudget();

    List<BudgetHistoryResponse> getBudgetHistory();

    BudgetResponse updateBudget(
            String budgetId,
            UpdateBudgetRequest request
    );

    void deleteBudget(
            String budgetId
    );

    BudgetSummaryResponse getBudgetSummary();

}