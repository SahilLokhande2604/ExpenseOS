package com.expenseos.service;

import com.expenseos.entity.AppUser;
import com.expenseos.entity.FinancialContext;
import com.expenseos.entity.Settlement;

public interface SettlementResolverService {

    Settlement getSettlement(
            String settlementId
    );

    FinancialContext getContext(
            String contextId
    );

    AppUser getPaidBy(
            String userId
    );

    AppUser getPaidTo(
            String userId
    );

}