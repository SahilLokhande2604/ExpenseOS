package com.expenseos.dto.response.expense;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class ExpenseResponse {

    private String expenseId;

    private String contextId;

    private String categoryId;

    private String categoryName;

    private String title;

    private String description;

    private BigDecimal totalAmount;

    private String paidByUserId;

    private String paidByDisplayName;

    private LocalDateTime expenseDate;

    private String createdByUserId;

    private String createdByDisplayName;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private List<ExpenseShareResponse> shares;

}