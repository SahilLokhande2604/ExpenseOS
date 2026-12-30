package com.expenseos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class ExpenseShareId implements Serializable {

    @Column(name = "expense_id")
    private String expenseId;

    @Column(name = "user_id")
    private String userId;

}