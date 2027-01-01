package com.expenseos.repository;

import com.expenseos.entity.Expense;
import com.expenseos.entity.FinancialContext;
import com.expenseos.enums.ExpenseStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ExpenseRepository
        extends JpaRepository<Expense, String> {

    List<Expense> findByContextAndExpenseStatusOrderByExpenseDateDescCreatedAtDesc(
            FinancialContext context,
            ExpenseStatus status
    );

    Optional<Expense> findByExpenseIdAndExpenseStatus(
            String expenseId,
            ExpenseStatus expenseStatus);

    List<Expense> findAllByContextContextIdAndExpenseStatusOrderByExpenseDateDescCreatedAtDesc(
            String contextId,
            ExpenseStatus expenseStatus
    );


    @Query("""
SELECT COALESCE(SUM(e.totalAmount), 0)
FROM Expense e
WHERE e.context = :context
AND e.expenseStatus = :status
AND e.expenseDate >= :startDate
AND e.expenseDate <= :endDate
""")
    BigDecimal getTotalExpenseAmount(
            @Param("context") FinancialContext context,
            @Param("status") ExpenseStatus status,
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate
    );

}