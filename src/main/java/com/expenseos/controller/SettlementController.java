package com.expenseos.controller;

import com.expenseos.dto.request.settlement.CreateSettlementRequest;
import com.expenseos.dto.response.ApiResponse;
import com.expenseos.dto.response.settlement.SettlementResponse;
import com.expenseos.service.SettlementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/settlements")
@RequiredArgsConstructor
public class SettlementController {

    private final SettlementService settlementService;

    @PostMapping
    public ResponseEntity<ApiResponse<SettlementResponse>> createSettlement(
            @Valid @RequestBody CreateSettlementRequest request) {

        SettlementResponse response =
                settlementService.createSettlement(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        ApiResponse.<SettlementResponse>builder()
                                .success(true)
                                .message("Settlement created successfully.")
                                .data(response)
                                .build()
                );
    }

    @GetMapping("/{settlementId}")
    public ResponseEntity<ApiResponse<SettlementResponse>> getSettlement(
            @PathVariable String settlementId) {

        SettlementResponse response =
                settlementService.getSettlement(
                        settlementId
                );

        return ResponseEntity.ok(
                ApiResponse.<SettlementResponse>builder()
                        .success(true)
                        .message("Settlement fetched successfully.")
                        .data(response)
                        .build()
        );
    }

    @GetMapping("/context/{contextId}")
    public ResponseEntity<ApiResponse<List<SettlementResponse>>> getSettlements(
            @PathVariable String contextId) {

        List<SettlementResponse> response =
                settlementService.getSettlements(
                        contextId
                );

        return ResponseEntity.ok(
                ApiResponse.<List<SettlementResponse>>builder()
                        .success(true)
                        .message("Settlements fetched successfully.")
                        .data(response)
                        .build()
        );
    }
}