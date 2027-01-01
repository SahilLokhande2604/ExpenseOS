package com.expenseos.service.impl;

import com.expenseos.entity.FinancialContext;
import com.expenseos.exception.ResourceNotFoundException;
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
}