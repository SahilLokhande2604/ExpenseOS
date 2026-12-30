package com.expenseos.controller;

import com.expenseos.dto.request.expense.CreateExpenseRequest;
import com.expenseos.dto.response.ApiResponse;
import com.expenseos.dto.response.expense.ExpenseResponse;
import com.expenseos.service.ExpenseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

}