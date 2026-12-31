package com.expenseos.service.impl;

import com.expenseos.entity.AppUser;
import com.expenseos.entity.FinancialContext;
import com.expenseos.entity.Settlement;
import com.expenseos.exception.ResourceNotFoundException;
import com.expenseos.exception.settlement.SettlementNotFoundException;
import com.expenseos.repository.AppUserRepository;
import com.expenseos.repository.FinancialContextRepository;
import com.expenseos.repository.SettlementRepository;
import com.expenseos.service.SettlementResolverService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SettlementResolverServiceImpl
        implements SettlementResolverService {

    private final SettlementRepository settlementRepository;
    private final FinancialContextRepository financialContextRepository;
    private final AppUserRepository appUserRepository;

    @Override
    public Settlement getSettlement(String settlementId) {

        return settlementRepository.findById(settlementId)
                .orElseThrow(() ->
                        new SettlementNotFoundException(
                                settlementId
                        )
                );
    }

    @Override
    public FinancialContext getContext(
            String contextId) {

        return financialContextRepository.findById(contextId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Context not found with id: "
                                        + contextId
                        )
                );
    }

    @Override
    public AppUser getPaidBy(
            String userId) {

        return appUserRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id: "
                                        + userId
                        )
                );
    }

    @Override
    public AppUser getPaidTo(
            String userId) {

        return appUserRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id: "
                                        + userId
                        )
                );
    }
}