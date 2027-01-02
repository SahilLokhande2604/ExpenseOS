package com.expenseos.repository;

import com.expenseos.entity.Expense;
import com.expenseos.entity.ExpenseShare;
import com.expenseos.entity.ExpenseShareId;
import com.expenseos.enums.ExpenseShareStatus;
import com.expenseos.enums.ExpenseStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface ExpenseShareRepository
        extends JpaRepository<ExpenseShare, ExpenseShareId> {

    List<ExpenseShare> findByExpenseAndShareStatus(
            Expense expense,
            ExpenseShareStatus status
    );

    List<ExpenseShare> findByExpenseInAndShareStatus(
            List<Expense> expenses,
            ExpenseShareStatus status
    );

    @Query("""
            SELECT COALESCE(SUM(es.owedAmount), 0)
            FROM ExpenseShare es
            WHERE es.user.userId = :userId
              AND es.expense.expenseStatus = :status
              AND es.expense.expenseDate BETWEEN :startDate AND :endDate
            """)
    BigDecimal getActualSpend(
            @Param("userId") String userId,
            @Param("status") ExpenseStatus status,
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate
    );

    @Query("""
SELECT
COALESCE(SUM(e.totalAmount),0)
-
COALESCE(SUM(es.owedAmount),0)
FROM ExpenseShare es
JOIN es.expense e
WHERE e.paidBy.userId = :userId
AND es.user.userId = :userId
AND e.expenseStatus = :status
AND e.expenseDate BETWEEN :startDate AND :endDate
""")
    BigDecimal getBudgetReceivable(
            @Param("userId") String userId,
            @Param("status") ExpenseStatus status,
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate
    );

    @Query("""
SELECT COALESCE(
    SUM(es.owedAmount),
    0
)
FROM ExpenseShare es
JOIN es.expense e
WHERE es.user.userId = :userId
AND e.paidBy.userId <> :userId
AND e.expenseStatus = :status
AND e.expenseDate BETWEEN :startDate AND :endDate
""")
    BigDecimal getBudgetPayable(
            @Param("userId") String userId,
            @Param("status") ExpenseStatus status,
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate
    );
}