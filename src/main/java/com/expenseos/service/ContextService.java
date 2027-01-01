package com.expenseos.service;

import com.expenseos.dto.response.context.PersonalContextResponse;
import com.expenseos.entity.FinancialContext;

public interface ContextService {

    PersonalContextResponse getPersonalContext();

    FinancialContext getPersonalContextEntity();

}