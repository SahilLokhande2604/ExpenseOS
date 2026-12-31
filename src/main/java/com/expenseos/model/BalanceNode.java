package com.expenseos.model;

import com.expenseos.entity.AppUser;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@AllArgsConstructor
public class BalanceNode {

    private final String userId;

    private final String displayName;

    private BigDecimal balance;

    public void reduceBalance(BigDecimal amount) {
        balance = balance.subtract(amount);
    }

    public boolean hasRemainingBalance() {
        return balance.compareTo(BigDecimal.ZERO) > 0;
    }
}