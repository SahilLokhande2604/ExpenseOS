package com.expenseos.controller;

import com.expenseos.dto.request.expense.CreateExpenseRequest;
import com.expenseos.dto.request.expense.UpdateExpenseRequest;
import com.expenseos.dto.response.ApiResponse;
import com.expenseos.dto.response.expense.ExpenseResponse;
import com.expenseos.service.ExpenseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService expenseService;

    @PostMapping
    public ResponseEntity<ApiResponse<ExpenseResponse>> createExpense(
            @Valid @RequestBody CreateExpenseRequest request) {

        ExpenseResponse response =
                expenseService.createExpense(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<ExpenseResponse>builder()
                        .success(true)
                        .message("Expense created successfully.")
                        .data(response)
                        .build());
    }

    @GetMapping("/{expenseId}")
    public ResponseEntity<ApiResponse<ExpenseResponse>> getExpense(
            @PathVariable String expenseId) {

        ExpenseResponse response =
                expenseService.getExpense(
                        expenseId
                );

        return ResponseEntity.ok(
                ApiResponse.<ExpenseResponse>builder()
                        .success(true)
                        .message("Expense fetched successfully.")
                        .data(response)
                        .build()
        );
    }

    @GetMapping("/groups/{contextId}")
    public ResponseEntity<ApiResponse<List<ExpenseResponse>>>
    getExpenses(
            @PathVariable
            String contextId) {

        List<ExpenseResponse> response =
                expenseService.getExpenses(
                        contextId
                );

        return ResponseEntity.ok(
                ApiResponse.<List<ExpenseResponse>>builder()
                        .success(true)
                        .message("Expenses fetched successfully.")
                        .data(response)
                        .build()
        );
    }

    @PutMapping("/{expenseId}")
    public ResponseEntity<ApiResponse<ExpenseResponse>> updateExpense(
            @PathVariable String expenseId,
            @Valid @RequestBody UpdateExpenseRequest request) {

        ExpenseResponse response =
                expenseService.updateExpense(expenseId, request);

        return ResponseEntity.ok(
                ApiResponse.<ExpenseResponse>builder()
                        .success(true)
                        .message("Expense updated successfully.")
                        .data(response)
                        .build()
        );
    }

    @DeleteMapping("/{expenseId}")
    public ResponseEntity<ApiResponse<Void>> deleteExpense(
            @PathVariable String expenseId) {

        expenseService.deleteExpense(expenseId);

        return ResponseEntity.ok(
                ApiResponse.<Void>builder()
                        .success(true)
                        .message("Expense deleted successfully.")
                        .build()
        );
    }

}