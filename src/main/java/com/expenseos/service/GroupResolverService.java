package com.expenseos.service;

import com.expenseos.entity.FinancialContext;

public interface GroupResolverService {

    FinancialContext getGroup(String contextId);

}