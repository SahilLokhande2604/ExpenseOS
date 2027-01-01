package com.expenseos.controller;

import com.expenseos.dto.request.budget.CreateBudgetRequest;
import com.expenseos.dto.request.budget.UpdateBudgetRequest;
import com.expenseos.dto.response.ApiResponse;
import com.expenseos.dto.response.budget.BudgetHistoryResponse;
import com.expenseos.dto.response.budget.BudgetResponse;
import com.expenseos.dto.response.budget.BudgetSummaryResponse;
import com.expenseos.service.BudgetService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/budgets")
@RequiredArgsConstructor
public class BudgetController {

    private final BudgetService budgetService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<BudgetResponse> createBudget(
            @Valid
            @RequestBody
            CreateBudgetRequest request
    ) {

        return ApiResponse.<BudgetResponse>builder()
                .success(true)
                .message("Budget created successfully.")
                .data(
                        budgetService.createBudget(
                                request
                        )
                )
                .build();
    }

    @GetMapping("/current")
    public ApiResponse<BudgetResponse> getCurrentBudget() {

        return ApiResponse.<BudgetResponse>builder()
                .success(true)
                .message("Current budget fetched successfully.")
                .data(
                        budgetService.getCurrentBudget()
                )
                .build();
    }

    @GetMapping("/summary")
    public ApiResponse<BudgetSummaryResponse> getBudgetSummary() {

        return ApiResponse.<BudgetSummaryResponse>builder()
                .success(true)
                .message("Budget summary fetched successfully.")
                .data(
                        budgetService.getBudgetSummary()
                )
                .build();
    }

    @GetMapping("/history")
    public ApiResponse<List<BudgetHistoryResponse>> getBudgetHistory() {

        return ApiResponse.<List<BudgetHistoryResponse>>builder()
                .success(true)
                .message("Budget history fetched successfully.")
                .data(
                        budgetService.getBudgetHistory()
                )
                .build();
    }

    @PutMapping("/{budgetId}")
    public ApiResponse<BudgetResponse> updateBudget(
            @PathVariable
            String budgetId,

            @Valid
            @RequestBody
            UpdateBudgetRequest request
    ) {

        return ApiResponse.<BudgetResponse>builder()
                .success(true)
                .message("Budget updated successfully.")
                .data(
                        budgetService.updateBudget(
                                budgetId,
                                request
                        )
                )
                .build();
    }

    @DeleteMapping("/{budgetId}")
    public ApiResponse<Void> deleteBudget(
            @PathVariable
            String budgetId
    ) {

        budgetService.deleteBudget(
                budgetId
        );

        return ApiResponse.<Void>builder()
                .success(true)
                .message("Budget deleted successfully.")
                .build();
    }

}