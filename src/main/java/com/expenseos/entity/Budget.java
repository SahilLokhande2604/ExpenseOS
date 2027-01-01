package com.expenseos.entity;

import com.expenseos.enums.BudgetStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "budget")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Budget {

    @Id
    @Column(
            name = "budget_id",
            nullable = false,
            length = 36
    )
    private String budgetId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "user_id",
            nullable = false
    )
    private AppUser user;

    @Column(
            name = "budget_amount",
            nullable = false,
            precision = 15,
            scale = 4
    )
    private BigDecimal budgetAmount;

    @Column(
            name = "start_date",
            nullable = false
    )
    private LocalDateTime startDate;

    @Column(
            name = "end_date",
            nullable = false
    )
    private LocalDateTime endDate;

    @Enumerated(EnumType.STRING)
    @Column(
            name = "budget_status",
            nullable = false,
            length = 20
    )
    private BudgetStatus budgetStatus;

    @Column(
            name = "created_at",
            nullable = false
    )
    private LocalDateTime createdAt;

    @Column(
            name = "updated_at",
            nullable = false
    )
    private LocalDateTime updatedAt;

}