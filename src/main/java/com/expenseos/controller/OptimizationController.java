package com.expenseos.controller;

import com.expenseos.dto.response.ApiResponse;
import com.expenseos.dto.response.optimization.OptimizationResponse;
import com.expenseos.service.OptimizationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/optimization")
public class OptimizationController {

    private final OptimizationService optimizationService;

    @GetMapping("/{contextId}")
    public ApiResponse<OptimizationResponse> getSettlementSuggestions(
            @PathVariable String contextId) {

        OptimizationResponse response =
                optimizationService.getSettlementSuggestions(
                        contextId
                );

        return ApiResponse.<OptimizationResponse>builder()
                .success(true)
                .message("Settlement suggestions retrieved successfully.")
                .data(response)
                .build();
    }
}
