package com.expenseos.dto.response.expense;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class ExpenseSummaryResponse {

    private String expenseId;

    private String title;

    private BigDecimal totalAmount;

    private String paidByDisplayName;

    private LocalDateTime expenseDate;

}