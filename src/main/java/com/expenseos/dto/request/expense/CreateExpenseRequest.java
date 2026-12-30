package com.expenseos.dto.request.expense;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateExpenseRequest {

    @NotBlank(message = "Context id is required.")
    private String contextId;

    private String categoryId;

    @NotBlank(message = "Title is required.")
    private String title;

    private String description;

    @NotNull(message = "Total amount is required.")
    @DecimalMin(
            value = "0.01",
            message = "Total amount must be greater than zero."
    )
    private BigDecimal totalAmount;

    @NotBlank(message = "Paid by user id is required.")
    private String paidByUserId;

    @NotNull(message = "Expense date is required.")
    private LocalDateTime expenseDate;

    @Valid
    @NotEmpty(message = "Expense must contain at least one share.")
    private List<ExpenseShareRequest> shares;

}