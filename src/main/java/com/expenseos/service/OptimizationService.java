package com.expenseos.service;

import com.expenseos.dto.response.optimization.OptimizationResponse;

public interface OptimizationService {

    OptimizationResponse getSettlementSuggestions(
            String contextId
    );
}