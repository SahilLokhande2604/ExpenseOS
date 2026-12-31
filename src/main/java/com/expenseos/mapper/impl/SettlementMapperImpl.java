package com.expenseos.mapper.impl;

import com.expenseos.dto.response.settlement.SettlementListResponse;
import com.expenseos.dto.response.settlement.SettlementResponse;
import com.expenseos.entity.AppUser;
import com.expenseos.entity.FinancialContext;
import com.expenseos.entity.Settlement;
import com.expenseos.mapper.SettlementMapper;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class SettlementMapperImpl
        implements SettlementMapper {

    @Override
    public Settlement toSettlement(
            FinancialContext context,
            AppUser paidBy,
            AppUser paidTo,
            AppUser createdBy,
            BigDecimal amount,
            LocalDateTime settlementDate) {

        return Settlement.builder()

                .settlementId(
                        UUID.randomUUID().toString()
                )

                .context(
                        context
                )

                .paidBy(
                        paidBy
                )

                .paidTo(
                        paidTo
                )

                .amount(
                        amount
                )

                .settlementDate(
                        settlementDate
                )

                .createdBy(
                        createdBy
                )

                .createdAt(
                        LocalDateTime.now()
                )

                .build();
    }

    @Override
    public SettlementResponse toSettlementResponse(
            Settlement settlement) {

        return SettlementResponse.builder()

                .settlementId(
                        settlement.getSettlementId()
                )

                .contextId(
                        settlement.getContext().getContextId()
                )

                .paidByUserId(
                        settlement.getPaidBy().getUserId()
                )

                .paidByDisplayName(
                        settlement.getPaidBy().getDisplayName()
                )

                .paidToUserId(
                        settlement.getPaidTo().getUserId()
                )

                .paidToDisplayName(
                        settlement.getPaidTo().getDisplayName()
                )

                .amount(
                        settlement.getAmount()
                )

                .settlementDate(
                        settlement.getSettlementDate()
                )

                .createdByUserId(
                        settlement.getCreatedBy().getUserId()
                )

                .createdByDisplayName(
                        settlement.getCreatedBy().getDisplayName()
                )

                .createdAt(
                        settlement.getCreatedAt()
                )

                .build();
    }

    @Override
    public SettlementListResponse toSettlementListResponse(
            Settlement settlement) {

        return (SettlementListResponse) SettlementListResponse.builder()

                .settlementId(
                        settlement.getSettlementId()
                )

                .contextId(
                        settlement.getContext().getContextId()
                )

                .paidByUserId(
                        settlement.getPaidBy().getUserId()
                )

                .paidByDisplayName(
                        settlement.getPaidBy().getDisplayName()
                )

                .paidToUserId(
                        settlement.getPaidTo().getUserId()
                )

                .paidToDisplayName(
                        settlement.getPaidTo().getDisplayName()
                )

                .amount(
                        settlement.getAmount()
                )

                .settlementDate(
                        settlement.getSettlementDate()
                )

                .createdByUserId(
                        settlement.getCreatedBy().getUserId()
                )

                .createdByDisplayName(
                        settlement.getCreatedBy().getDisplayName()
                )

                .createdAt(
                        settlement.getCreatedAt()
                )

                .build();
    }

}