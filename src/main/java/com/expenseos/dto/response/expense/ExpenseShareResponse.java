package com.expenseos.dto.response.expense;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class ExpenseShareResponse {

    private String userId;

    private String displayName;

    private BigDecimal owedAmount;

}