package com.expenseos.dto.request.expense;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExpenseShareRequest {

    @NotBlank(message = "User id is required.")
    private String userId;

    @NotNull(message = "Owed amount is required.")
    @DecimalMin(
            value = "0.00",
            inclusive = true,
            message = "Owed amount cannot be negative."
    )
    private BigDecimal owedAmount;

}