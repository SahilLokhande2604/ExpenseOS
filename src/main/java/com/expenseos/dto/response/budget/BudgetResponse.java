package com.expenseos.dto.response.budget;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Builder
@AllArgsConstructor
public class BudgetResponse {

    private String budgetId;

    private BigDecimal budgetAmount;

    private LocalDateTime startDate;

    private LocalDateTime endDate;

    private String budgetStatus;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}