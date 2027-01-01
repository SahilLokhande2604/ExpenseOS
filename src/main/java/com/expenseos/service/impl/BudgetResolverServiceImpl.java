package com.expenseos.service.impl;

import com.expenseos.entity.AppUser;
import com.expenseos.entity.Budget;
import com.expenseos.enums.BudgetStatus;
import com.expenseos.exception.budget.BudgetNotFoundException;
import com.expenseos.repository.BudgetRepository;
import com.expenseos.service.BudgetResolverService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BudgetResolverServiceImpl
        implements BudgetResolverService {

    private final BudgetRepository budgetRepository;

    @Override
    public Budget getBudget(
            String budgetId
    ) {

        return budgetRepository
                .findByBudgetId(budgetId)
                .orElseThrow(() ->
                        new BudgetNotFoundException(
                                "Budget not found."
                        ));

    }

    @Override
    public Budget getActiveBudget(
            String budgetId
    ) {

        return budgetRepository
                .findByBudgetIdAndBudgetStatus(
                        budgetId,
                        BudgetStatus.ACTIVE
                )
                .orElseThrow(() ->
                        new BudgetNotFoundException(
                                "Active budget not found."
                        ));

    }

    @Override
    public Budget getCurrentBudget(
            AppUser user,
            LocalDateTime date
    ) {

        return budgetRepository
                .findByUserAndBudgetStatusAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                        user,
                        BudgetStatus.ACTIVE,
                        date,
                        date
                )
                .orElseThrow(() ->
                        new BudgetNotFoundException(
                                "No active budget found."
                        ));

    }

}