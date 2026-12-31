package com.expenseos.dto.request.expense;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateExpenseRequest {

    private String categoryId;

    @NotBlank
    @Size(max = 150)
    private String title;

    @Size(max = 500)
    private String description;

    @NotNull
    @DecimalMin(value = "0.01")
    private BigDecimal totalAmount;

    @NotBlank
    private String paidByUserId;

    @NotNull
    private LocalDateTime expenseDate;

    @NotEmpty
    @Valid
    private List<ExpenseShareRequest> shares;
}