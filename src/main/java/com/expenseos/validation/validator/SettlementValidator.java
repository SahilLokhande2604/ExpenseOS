package com.expenseos.validation.validator;

import com.expenseos.dto.request.settlement.CreateSettlementRequest;
import com.expenseos.entity.AppUser;
import com.expenseos.entity.FinancialContext;

public interface SettlementValidator {

    void validateCreateSettlement(
            CreateSettlementRequest request,
            FinancialContext context,
            AppUser paidBy,
            AppUser paidTo
    );

}