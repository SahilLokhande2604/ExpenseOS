package com.expenseos.mapper;

import com.expenseos.dto.response.settlement.SettlementListResponse;
import com.expenseos.dto.response.settlement.SettlementResponse;
import com.expenseos.entity.AppUser;
import com.expenseos.entity.FinancialContext;
import com.expenseos.entity.Settlement;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface SettlementMapper {

    Settlement toSettlement(
            FinancialContext context,
            AppUser paidBy,
            AppUser paidTo,
            AppUser createdBy,
            BigDecimal amount,
            LocalDateTime settlementDate
    );

    SettlementResponse toSettlementResponse(
            Settlement settlement
    );

    SettlementListResponse toSettlementListResponse(
            Settlement settlement
    );

}