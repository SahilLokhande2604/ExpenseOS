package com.expenseos.service.impl;

import com.expenseos.entity.AppUser;
import com.expenseos.entity.FinancialContext;
import com.expenseos.enums.ContextStatus;
import com.expenseos.enums.ContextType;
import com.expenseos.exception.ResourceNotFoundException;
import com.expenseos.exception.context.ContextNotFoundException;
import com.expenseos.repository.FinancialContextRepository;
import com.expenseos.service.ContextResolverService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ContextResolverServiceImpl implements ContextResolverService {

    private final FinancialContextRepository financialContextRepository;

    @Override
    public FinancialContext getContext(String contextId) {

        return financialContextRepository
                .findByContextId(contextId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Financial Context contextId" + contextId + " not found."));
    }

    @Override
    public FinancialContext getPersonalContext(
            AppUser user
    ) {

        return financialContextRepository
                .findByCreatedBy_UserIdAndContextTypeAndContextStatus(user.getUserId(),
                    ContextType.PERSONAL,
                    ContextStatus.ACTIVE
                )
                .orElseThrow(() ->
                        new ContextNotFoundException(
                                "Personal context not found."
                        )
                );
    }
}