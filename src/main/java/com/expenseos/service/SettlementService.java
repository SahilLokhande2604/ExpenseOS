package com.expenseos.service;

import com.expenseos.dto.request.settlement.CreateSettlementRequest;
import com.expenseos.dto.response.settlement.SettlementListResponse;
import com.expenseos.dto.response.settlement.SettlementResponse;

import java.util.List;

public interface SettlementService {

    SettlementResponse createSettlement(
            CreateSettlementRequest request
    );

    SettlementResponse getSettlement(
            String settlementId
    );

    List<SettlementResponse> getSettlements(
            String contextId
    );

}