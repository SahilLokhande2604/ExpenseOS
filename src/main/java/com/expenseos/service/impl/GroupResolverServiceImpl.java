package com.expenseos.service.impl;

import com.expenseos.entity.FinancialContext;
import com.expenseos.exception.group.GroupNotFoundException;
import com.expenseos.repository.FinancialContextRepository;
import com.expenseos.service.GroupResolverService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GroupResolverServiceImpl
        implements GroupResolverService {

    private final FinancialContextRepository financialContextRepository;

    @Override
    public FinancialContext getGroup(String contextId) {

        return financialContextRepository
                .findById(contextId)
                .orElseThrow(() ->
                        new GroupNotFoundException(
                                "Group not found with id: " + contextId
                        ));

    }

}