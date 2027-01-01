package com.expenseos.service;

import com.expenseos.entity.AppUser;
import com.expenseos.entity.Budget;

import java.time.LocalDate;
import java.time.LocalDateTime;

public interface BudgetResolverService {

    Budget getBudget(
            String budgetId
    );

    Budget getActiveBudget(
            String budgetId
    );

    Budget getCurrentBudget(
            AppUser user,
            LocalDateTime currentDateTime
    );
}