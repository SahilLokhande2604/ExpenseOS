package com.expenseos.dto.response.personalexpense;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PersonalExpenseResponse {

    private String expenseId;

    private String title;

    private String description;

    private BigDecimal amount;

    private String categoryId;

    private String categoryName;

    private LocalDateTime expenseDate;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}