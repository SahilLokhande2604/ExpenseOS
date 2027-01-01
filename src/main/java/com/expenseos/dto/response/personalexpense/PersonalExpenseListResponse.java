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
public class PersonalExpenseListResponse {

    private String expenseId;

    private String title;

    private BigDecimal amount;

    private String categoryName;

    private LocalDateTime expenseDate;

}