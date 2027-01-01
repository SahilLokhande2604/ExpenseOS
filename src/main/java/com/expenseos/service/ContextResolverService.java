package com.expenseos.service;

import com.expenseos.entity.AppUser;
import com.expenseos.entity.FinancialContext;

public interface ContextResolverService {

    FinancialContext getContext(String contextId);

    FinancialContext getPersonalContext(
            AppUser user
    );

}