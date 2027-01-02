package com.expenseos.dto.response.budget;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BudgetSummaryResponse {

    private String budgetId;

    private BigDecimal budgetAmount;

    /**
     * Total money that has left the user's pocket.
     * Includes personal expenses + group expenses paid by the user.
     */
    private BigDecimal cashOutflow;

    /**
     * User's actual expense.
     * Personal expenses +
     * user's own share in group expenses.
     */
    private BigDecimal actualSpend;

    /**
     * Outstanding amount the user will receive.
     */
    private BigDecimal budgetReceivable;

    /**
     * Outstanding amount the user needs to pay.
     */
    private BigDecimal budgetPayable;

    /**
     * budgetAmount - actualSpend
     */
    private BigDecimal remainingBudget;

    /**
     * actualSpend / budgetAmount
     */
    private BigDecimal utilizationPercentage;

    private BigDecimal dailyAvailableBudget;

    private Integer totalDays;

    private Integer elapsedDays;

    private Integer remainingDays;

    private String budgetHealth;

    private LocalDateTime startDate;

    private LocalDateTime endDate;

}