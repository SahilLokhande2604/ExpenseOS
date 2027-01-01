package com.expenseos.mapper.impl;

import com.expenseos.dto.request.budget.CreateBudgetRequest;
import com.expenseos.dto.request.budget.UpdateBudgetRequest;
import com.expenseos.dto.response.budget.BudgetHistoryResponse;
import com.expenseos.dto.response.budget.BudgetResponse;
import com.expenseos.entity.AppUser;
import com.expenseos.entity.Budget;
import com.expenseos.enums.BudgetStatus;
import com.expenseos.mapper.BudgetMapper;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class BudgetMapperImpl
        implements BudgetMapper {

    @Override
    public BudgetResponse toResponse(
            Budget budget
    ) {

        return BudgetResponse.builder()
                .budgetId(
                        budget.getBudgetId()
                )
                .budgetAmount(
                        budget.getBudgetAmount()
                )
                .startDate(
                        budget.getStartDate()
                )
                .endDate(
                        budget.getEndDate()
                )
                .budgetStatus(
                        budget.getBudgetStatus().name()
                )
                .createdAt(
                        budget.getCreatedAt()
                )
                .updatedAt(
                        budget.getUpdatedAt()
                )
                .build();

    }

    @Override
    public BudgetHistoryResponse toHistoryResponse(
            Budget budget
    ) {

        return BudgetHistoryResponse.builder()
                .budgetId(
                        budget.getBudgetId()
                )
                .budgetAmount(
                        budget.getBudgetAmount()
                )
                .startDate(
                        budget.getStartDate()
                )
                .endDate(
                        budget.getEndDate()
                )
                .budgetStatus(
                        budget.getBudgetStatus().name()
                )
                .build();

    }

    @Override
    public Budget toBudget(
            CreateBudgetRequest request,
            AppUser user
    ) {

        LocalDateTime now = LocalDateTime.now();

        return Budget.builder()
                .budgetId(UUID.randomUUID().toString())
                .user(user)
                .budgetAmount(request.getBudgetAmount())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .budgetStatus(BudgetStatus.ACTIVE)
                .createdAt(now)
                .updatedAt(now)
                .build();

    }

    @Override
    public void updateBudget(
            Budget budget,
            UpdateBudgetRequest request
    ) {

        budget.setBudgetAmount(
                request.getBudgetAmount()
        );

        budget.setStartDate(
                request.getStartDate()
        );

        budget.setEndDate(
                request.getEndDate()
        );

        budget.setUpdatedAt(
                LocalDateTime.now()
        );

    }

}