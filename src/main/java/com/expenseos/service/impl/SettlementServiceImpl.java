package com.expenseos.service.impl;

import com.expenseos.dto.request.settlement.CreateSettlementRequest;
import com.expenseos.dto.response.settlement.SettlementResponse;
import com.expenseos.entity.*;
import com.expenseos.exception.ResourceNotFoundException;
import com.expenseos.mapper.SettlementMapper;
import com.expenseos.repository.ContextMemberRepository;
import com.expenseos.repository.SettlementRepository;
import com.expenseos.security.SecurityUtils;
import com.expenseos.service.*;
import com.expenseos.validation.validator.SettlementValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class SettlementServiceImpl
        implements SettlementService {

    private final SettlementRepository settlementRepository;
    private final SettlementMapper settlementMapper;
    private final SettlementValidator settlementValidator;
    private final SettlementResolverService settlementResolverService;
    private final LedgerService ledgerService;
    private final NetBalanceService netBalanceService;
    private final UserResolverService userResolverService;
    private final ContextMemberRepository contextMemberRepository;

    @Override
    public SettlementResponse createSettlement(
            CreateSettlementRequest request) {

        FinancialContext context =
                settlementResolverService.getContext(
                        request.getContextId()
                );

        AppUser paidBy =
                settlementResolverService.getPaidBy(
                        request.getPaidByUserId()
                );

        AppUser paidTo =
                settlementResolverService.getPaidTo(
                        request.getPaidToUserId()
                );

        AppUser createdBy =
                userResolverService.getRegisteredUser(
                        SecurityUtils.getCurrentUserId()
                );

        settlementValidator.validateCreateSettlement(
                request,
                context,
                paidBy,
                paidTo
        );

        Settlement settlement =
                settlementMapper.toSettlement(
                        context,
                        paidBy,
                        paidTo,
                        createdBy,
                        request.getAmount(),
                        request.getSettlementDate()
                );

        settlement =
                settlementRepository.save(
                        settlement
                );

        List<LedgerEntry> ledgerEntries =
                ledgerService.createSettlementLedgerEntries(
                        settlement
                );

        ledgerEntries =
                ledgerService.saveLedgerEntries(
                        ledgerEntries
                );

        netBalanceService.applyLedgerEntries(
                ledgerEntries
        );

        return buildSettlementResponse(settlement);
    }


    @Override
    @Transactional(readOnly = true)
    public SettlementResponse getSettlement(
            String settlementId) {

        Settlement settlement =
                settlementResolverService.getSettlement(
                        settlementId
                );

        return buildSettlementResponse(settlement);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SettlementResponse> getSettlements(
            String contextId) {

        FinancialContext context =
                settlementResolverService.getContext(
                        contextId
                );

        List<Settlement> settlements =
                settlementRepository
                        .findByContextOrderBySettlementDateDescCreatedAtDesc(
                                context
                        );

        return settlements.stream()
                .map(this::buildSettlementResponse)
                .toList();
    }

    private SettlementResponse buildSettlementResponse(
            Settlement settlement) {

        SettlementResponse response =
                settlementMapper.toSettlementResponse(settlement);

        String contextId =
                settlement.getContext().getContextId();

        response.setPaidByDisplayName(
                getContextMember(
                        contextId,
                        settlement.getPaidBy().getUserId())
                        .getAliasName());

        response.setPaidToDisplayName(
                getContextMember(
                        contextId,
                        settlement.getPaidTo().getUserId())
                        .getAliasName());

        response.setCreatedByDisplayName(
                getContextMember(
                        contextId,
                        settlement.getCreatedBy().getUserId())
                        .getAliasName());

        return response;
    }

    private ContextMember getContextMember(
            String contextId,
            String userId) {

        return contextMemberRepository
                .findByContext_ContextIdAndUser_UserId(
                        contextId,
                        userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Context member not found for user: "
                                        + userId));
    }
}