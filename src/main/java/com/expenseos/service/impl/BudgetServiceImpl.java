package com.expenseos.service.impl;

import com.expenseos.dto.request.budget.CreateBudgetRequest;
import com.expenseos.dto.request.budget.UpdateBudgetRequest;
import com.expenseos.dto.response.budget.BudgetHistoryResponse;
import com.expenseos.dto.response.budget.BudgetResponse;
import com.expenseos.dto.response.budget.BudgetSummaryResponse;
import com.expenseos.entity.AppUser;
import com.expenseos.entity.Budget;
import com.expenseos.entity.FinancialContext;
import com.expenseos.enums.BudgetHealth;
import com.expenseos.enums.BudgetStatus;
import com.expenseos.enums.ExpenseStatus;
import com.expenseos.mapper.BudgetMapper;
import com.expenseos.repository.BudgetRepository;
import com.expenseos.repository.ExpenseRepository;
import com.expenseos.repository.ExpenseShareRepository;
import com.expenseos.repository.NetBalanceRepository;
import com.expenseos.security.SecurityUtils;
import com.expenseos.service.*;
import com.expenseos.validation.validator.BudgetValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BudgetServiceImpl
        implements BudgetService {

    private final BudgetRepository budgetRepository;

    private final BudgetMapper budgetMapper;

    private final BudgetValidator budgetValidator;

    private final BudgetResolverService budgetResolverService;

    private final UserResolverService userResolverService;

    private final ExpenseRepository expenseRepository;

    private final ExpenseShareRepository expenseShareRepository;


    private static final BigDecimal WARNING_THRESHOLD =
            BigDecimal.valueOf(70);

    private static final BigDecimal CRITICAL_THRESHOLD =
            BigDecimal.valueOf(85);

    private static final BigDecimal EXCEEDED_THRESHOLD =
            BigDecimal.valueOf(100);


    @Override
    public BudgetResponse createBudget(
            CreateBudgetRequest request
    ) {

        AppUser currentUser = userResolverService.getRegisteredUser(
                SecurityUtils.getCurrentUserId()
        );

        budgetValidator.validateCreate(
                request,
                currentUser
        );

        Budget budget = budgetMapper.toBudget(
                request,
                currentUser
        );

        Budget savedBudget = budgetRepository.save(
                budget
        );

        return budgetMapper.toResponse(
                savedBudget
        );
    }

    @Override
    @Transactional(readOnly = true)
    public BudgetResponse getCurrentBudget() {

        AppUser currentUser = userResolverService.getRegisteredUser(
                SecurityUtils.getCurrentUserId()
        );

        Budget budget = budgetResolverService.getCurrentBudget(
                currentUser,
                LocalDateTime.now()
        );

        return budgetMapper.toResponse(
                budget
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<BudgetHistoryResponse> getBudgetHistory() {

        AppUser currentUser = userResolverService.getRegisteredUser(
                SecurityUtils.getCurrentUserId()
        );

        return budgetRepository
                .findAllByUserUserIdOrderByStartDateDesc(
                        currentUser.getUserId()
                )
                .stream()
                .map(
                        budgetMapper::toHistoryResponse
                )
                .toList();
    }

    @Override
    public BudgetResponse updateBudget(
            String budgetId,
            UpdateBudgetRequest request
    ) {

        AppUser currentUser = userResolverService.getRegisteredUser(
                SecurityUtils.getCurrentUserId()
        );

        Budget budget = budgetResolverService.getBudget(
                budgetId
        );

        budgetValidator.validateUpdate(
                budget,
                request,
                currentUser
        );

        budgetMapper.updateBudget(
                budget,
                request
        );

        Budget updatedBudget = budgetRepository.save(
                budget
        );

        return budgetMapper.toResponse(
                updatedBudget
        );
    }

    @Override
    public void deleteBudget(
            String budgetId
    ) {

        AppUser currentUser = userResolverService.getRegisteredUser(
                SecurityUtils.getCurrentUserId()
        );

        Budget budget = budgetResolverService.getActiveBudget(
                budgetId
        );

        budgetValidator.validateDelete(
                budget,
                currentUser
        );

        budget.setBudgetStatus(
                BudgetStatus.CLOSED
        );

        budget.setUpdatedAt(
                LocalDateTime.now()
        );

        budgetRepository.save(
                budget
        );
    }

    @Override
    @Transactional(readOnly = true)
    public BudgetSummaryResponse getBudgetSummary() {

        AppUser currentUser = userResolverService.getRegisteredUser(
                SecurityUtils.getCurrentUserId()
        );

        Budget budget = budgetResolverService.getCurrentBudget(
                currentUser,
                LocalDateTime.now()
        );

        BigDecimal cashOutflow =
                expenseRepository.getTotalExpenseAmountByPaidUser(
                        currentUser.getUserId(),
                        ExpenseStatus.ACTIVE,
                        budget.getStartDate(),
                        budget.getEndDate()
                );

        BigDecimal actualSpend =
                expenseShareRepository.getActualSpend(
                        currentUser.getUserId(),
                        ExpenseStatus.ACTIVE,
                        budget.getStartDate(),
                        budget.getEndDate()
                );

        BigDecimal budgetReceivable =
                expenseShareRepository.getBudgetReceivable(
                        currentUser.getUserId(),
                        ExpenseStatus.ACTIVE,
                        budget.getStartDate(),
                        budget.getEndDate()
                );

        BigDecimal budgetPayable =
                expenseShareRepository.getBudgetPayable(
                        currentUser.getUserId(),
                        ExpenseStatus.ACTIVE,
                        budget.getStartDate(),
                        budget.getEndDate()
                );

        return buildBudgetSummary(
                budget,
                cashOutflow,
                actualSpend,
                budgetReceivable,
                budgetPayable
        );
    }

    private BudgetSummaryResponse buildBudgetSummary(
            Budget budget,
            BigDecimal cashOutflow,
            BigDecimal actualSpend,
            BigDecimal budgetReceivable,
            BigDecimal budgetPayable
    ) {

        cashOutflow = cashOutflow == null
                ? BigDecimal.ZERO
                : cashOutflow;

        actualSpend = actualSpend == null
                ? BigDecimal.ZERO
                : actualSpend;

        budgetReceivable = budgetReceivable == null
                ? BigDecimal.ZERO
                : budgetReceivable;

        budgetPayable = budgetPayable == null
                ? BigDecimal.ZERO
                : budgetPayable;

        BigDecimal budgetAmount = budget.getBudgetAmount();

        BigDecimal remainingBudget =
                budgetAmount.subtract(actualSpend);

        BigDecimal utilization =
                calculateUtilization(
                        budgetAmount,
                        actualSpend
                );

        LocalDate startDate =
                budget.getStartDate().toLocalDate();

        LocalDate endDate =
                budget.getEndDate().toLocalDate();

        int totalDays =
                (int) ChronoUnit.DAYS.between(
                        startDate,
                        endDate
                ) + 1;

        int elapsedDays =
                calculateElapsedDays(
                        budget.getStartDate(),
                        budget.getEndDate()
                );

        int remainingDays =
                Math.max(
                        totalDays - elapsedDays,
                        0
                );

        BigDecimal dailyBudget =
                calculateDailyBudget(
                        remainingBudget,
                        remainingDays
                );

        return BudgetSummaryResponse.builder()
                .budgetId(
                        budget.getBudgetId()
                )
                .budgetAmount(
                        budgetAmount
                )
                .cashOutflow(
                        cashOutflow
                )
                .actualSpend(
                        actualSpend
                )
                .budgetReceivable(
                        budgetReceivable
                )

                .budgetPayable(
                        budgetPayable
                )
                .remainingBudget(
                        remainingBudget
                )
                .utilizationPercentage(
                        utilization
                )
                .dailyAvailableBudget(
                        dailyBudget
                )
                .totalDays(
                        totalDays
                )
                .elapsedDays(
                        elapsedDays
                )
                .remainingDays(
                        remainingDays
                )
                .budgetHealth(
                        getBudgetHealth(
                                utilization
                        ).name()
                )
                .startDate(
                        budget.getStartDate()
                )
                .endDate(
                        budget.getEndDate()
                )
                .build();
    }

    private BigDecimal calculateUtilization(
            BigDecimal budgetAmount,
            BigDecimal totalSpent
    ) {

        if (budgetAmount.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }

        return totalSpent
                .multiply(BigDecimal.valueOf(100))
                .divide(
                        budgetAmount,
                        2,
                        RoundingMode.HALF_UP
                );
    }

    private int calculateElapsedDays(
            LocalDateTime startDate,
            LocalDateTime endDate
    ) {

        LocalDate today = LocalDate.now();

        LocalDate start = startDate.toLocalDate();
        LocalDate end = endDate.toLocalDate();

        if (today.isBefore(start)) {
            return 0;
        }

        if (today.isAfter(end)) {
            return (int) ChronoUnit.DAYS.between(start, end) + 1;
        }

        return (int) ChronoUnit.DAYS.between(start, today) + 1;
    }

    private BigDecimal calculateDailyBudget(
            BigDecimal remainingBudget,
            int remainingDays
    ) {

        if (remainingDays <= 0) {
            return BigDecimal.ZERO;
        }

        return remainingBudget.divide(
                BigDecimal.valueOf(remainingDays),
                2,
                RoundingMode.HALF_UP
        );
    }

    private BudgetHealth getBudgetHealth(
            BigDecimal utilization
    ) {

        if (utilization.compareTo(EXCEEDED_THRESHOLD) >= 0) {
            return BudgetHealth.EXCEEDED;
        }

        if (utilization.compareTo(CRITICAL_THRESHOLD) >= 0) {
            return BudgetHealth.CRITICAL;
        }

        if (utilization.compareTo(WARNING_THRESHOLD) >= 0) {
            return BudgetHealth.WARNING;
        }

        return BudgetHealth.SAFE;
    }
}