package com.expenseos.validation.validator.impl;

import com.expenseos.dto.request.budget.CreateBudgetRequest;
import com.expenseos.dto.request.budget.UpdateBudgetRequest;
import com.expenseos.entity.AppUser;
import com.expenseos.entity.Budget;
import com.expenseos.enums.BudgetStatus;
import com.expenseos.exception.BadRequestException;
import com.expenseos.repository.BudgetRepository;
import com.expenseos.validation.validator.BudgetValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class BudgetValidatorImpl
        implements BudgetValidator {

    private final BudgetRepository budgetRepository;

    @Override
    public void validateCreate(
            CreateBudgetRequest request,
            AppUser currentUser
    ) {

        validateDateRange(
                request.getStartDate(),
                request.getEndDate()
        );

        if (budgetRepository.existsByUserUserIdAndBudgetStatus(
                currentUser.getUserId(),
                BudgetStatus.ACTIVE
        )) {

            throw new BadRequestException(
                    "An active budget already exists."
            );

        }

        validateOverlap(
                currentUser.getUserId(),
                request.getStartDate(),
                request.getEndDate()
        );

    }

    @Override
    public void validateUpdate(
            Budget budget,
            UpdateBudgetRequest request,
            AppUser currentUser
    ) {

        validateOwnership(
                budget,
                currentUser
        );

        validateDateRange(
                request.getStartDate(),
                request.getEndDate()
        );

        if (budgetRepository
                .existsByUserUserIdAndBudgetIdNotAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                        currentUser.getUserId(),
                        budget.getBudgetId(),
                        request.getEndDate(),
                        request.getStartDate()
                )) {

            throw new BadRequestException(
                    "Budget duration overlaps with another budget."
            );

        }

        if (budget.getBudgetStatus() != BudgetStatus.ACTIVE) {

            throw new BadRequestException(
                    "Only active budgets can be updated."
            );

        }

    }

    @Override
    public void validateDelete(
            Budget budget,
            AppUser currentUser
    ) {

        validateOwnership(
                budget,
                currentUser
        );

        if (budget.getBudgetStatus() != BudgetStatus.ACTIVE) {

            throw new BadRequestException(
                    "Budget is already closed."
            );

        }

    }

    private void validateOwnership(
            Budget budget,
            AppUser currentUser
    ) {

        if (!budget.getUser()
                .getUserId()
                .equals(currentUser.getUserId())) {

            throw new BadRequestException(
                    "You are not allowed to access this budget."
            );

        }

    }

    private void validateDateRange(
            LocalDateTime startDate,
            LocalDateTime endDate
    ) {

        if (startDate.isAfter(endDate)) {
            throw new BadRequestException(
                    "Start date cannot be after end date."
            );
        }
    }

    private void validateOverlap(
            String userId,
            LocalDateTime startDate,
            LocalDateTime endDate
    ) {

        if (budgetRepository
                .existsByUserUserIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                        userId,
                        endDate,
                        startDate
                )) {

            throw new BadRequestException(
                    "Budget duration overlaps with an existing budget."
            );
        }
    }

}