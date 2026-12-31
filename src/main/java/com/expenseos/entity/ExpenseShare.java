package com.expenseos.entity;

import com.expenseos.enums.ExpenseShareStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "expense_share")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExpenseShare {

    @EmbeddedId
    private ExpenseShareId expenseShareId;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("expenseId")
    @JoinColumn(name = "expense_id")
    private Expense expense;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("userId")
    @JoinColumn(name = "user_id")
    private AppUser user;

    @Column(name = "owed_amount", nullable = false)
    private BigDecimal owedAmount;

    @Enumerated(EnumType.STRING)
    @Column(
            name = "share_status",
            nullable = false
    )
    private ExpenseShareStatus shareStatus;

}