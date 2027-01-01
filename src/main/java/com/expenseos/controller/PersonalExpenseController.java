package com.expenseos.controller;

import com.expenseos.dto.request.personalexpense.CreatePersonalExpenseRequest;
import com.expenseos.dto.request.personalexpense.UpdatePersonalExpenseRequest;
import com.expenseos.dto.response.ApiResponse;
import com.expenseos.dto.response.personalexpense.PersonalExpenseListResponse;
import com.expenseos.dto.response.personalexpense.PersonalExpenseResponse;
import com.expenseos.service.PersonalExpenseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/personal-expenses")
public class PersonalExpenseController {

    private final PersonalExpenseService personalExpenseService;

    @PostMapping
    public ApiResponse<PersonalExpenseResponse> createExpense(
            @Valid
            @RequestBody
            CreatePersonalExpenseRequest request
    ) {

        return ApiResponse.<PersonalExpenseResponse>builder()
                .success(true)
                .message("Personal expense created successfully.")
                .data(
                        personalExpenseService.createExpense(
                                request
                        )
                )
                .build();

    }

    @GetMapping
    public ApiResponse<List<PersonalExpenseListResponse>> getAllExpenses() {

        return ApiResponse.<List<PersonalExpenseListResponse>>builder()
                .success(true)
                .message("Personal expenses fetched successfully.")
                .data(
                        personalExpenseService.getAllExpenses()
                )
                .build();

    }

    @GetMapping("/{expenseId}")
    public ApiResponse<PersonalExpenseResponse> getExpense(
            @PathVariable
            String expenseId
    ) {

        return ApiResponse.<PersonalExpenseResponse>builder()
                .success(true)
                .message("Personal expense fetched successfully.")
                .data(
                        personalExpenseService.getExpense(
                                expenseId
                        )
                )
                .build();

    }

    @PutMapping("/{expenseId}")
    public ApiResponse<PersonalExpenseResponse> updateExpense(
            @PathVariable
            String expenseId,

            @Valid
            @RequestBody
            UpdatePersonalExpenseRequest request
    ) {

        return ApiResponse.<PersonalExpenseResponse>builder()
                .success(true)
                .message("Personal expense updated successfully.")
                .data(
                        personalExpenseService.updateExpense(
                                expenseId,
                                request
                        )
                )
                .build();

    }

    @DeleteMapping("/{expenseId}")
    public ApiResponse<Void> deleteExpense(
            @PathVariable
            String expenseId
    ) {

        personalExpenseService.deleteExpense(
                expenseId
        );

        return ApiResponse.<Void>builder()
                .success(true)
                .message("Personal expense deleted successfully.")
                .build();

    }

}