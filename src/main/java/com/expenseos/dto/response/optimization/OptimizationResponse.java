package com.expenseos.dto.response.optimization;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class OptimizationResponse {

    private String contextId;

    private Integer totalTransactions;

    private List<SettlementSuggestionResponse> transactions;
}