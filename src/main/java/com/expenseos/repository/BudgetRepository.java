package com.expenseos.repository;

import com.expenseos.entity.AppUser;
import com.expenseos.entity.Budget;
import com.expenseos.enums.BudgetStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface BudgetRepository
        extends JpaRepository<Budget, String> {

    Optional<Budget> findByBudgetIdAndUserUserId(
            String budgetId,
            String userId
    );

    Optional<Budget> findByUserUserIdAndBudgetStatus(
            String userId,
            BudgetStatus budgetStatus
    );

    boolean existsByUserUserIdAndBudgetStatus(
            String userId,
            BudgetStatus budgetStatus
    );

    List<Budget> findAllByUserUserIdOrderByStartDateDesc(
            String userId
    );

    List<Budget> findAllByUserUserIdAndBudgetStatusOrderByStartDateDesc(
            String userId,
            BudgetStatus budgetStatus
    );

    boolean existsByUserUserIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            String userId,
            LocalDateTime endDate,
            LocalDateTime startDate
    );

    boolean existsByUserUserIdAndBudgetIdNotAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            String userId,
            String budgetId,
            LocalDateTime endDate,
            LocalDateTime startDate
    );

    Optional<Budget> findByBudgetId(
            String budgetId
    );

    Optional<Budget> findByBudgetIdAndBudgetStatus(
            String budgetId,
            BudgetStatus budgetStatus
    );

    Optional<Budget> findByUserAndBudgetStatusAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            AppUser user,
            BudgetStatus budgetStatus,
            LocalDateTime startDate,
            LocalDateTime endDate
    );

    List<Budget> findAllByBudgetStatus(BudgetStatus status);

}