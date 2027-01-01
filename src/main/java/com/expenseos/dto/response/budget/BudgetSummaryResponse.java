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
public class BudgetSummaryResponse {

    private String budgetId;

    private BigDecimal budgetAmount;

    private BigDecimal totalSpent;

    private BigDecimal remainingBudget;

    private BigDecimal utilizationPercentage;

    private BigDecimal dailyAvailableBudget;

    private Integer totalDays;

    private Integer elapsedDays;

    private Integer remainingDays;

    private String budgetHealth;

    private LocalDateTime startDate;

    private LocalDateTime endDate;

}