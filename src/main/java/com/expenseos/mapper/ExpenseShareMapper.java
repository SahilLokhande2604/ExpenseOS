package com.expenseos.mapper;

import com.expenseos.dto.request.expense.ExpenseShareRequest;
import com.expenseos.dto.response.expense.ExpenseShareResponse;
import com.expenseos.entity.AppUser;
import com.expenseos.entity.ContextMember;
import com.expenseos.entity.Expense;
import com.expenseos.entity.ExpenseShare;

public interface ExpenseShareMapper {

    ExpenseShare toExpenseShare(
            Expense expense,
            AppUser participant,
            ExpenseShareRequest request
    );

    ExpenseShareResponse toExpenseShareResponse(
            ExpenseShare expenseShare,
            String aliasName
    );

    ExpenseShare toExpenseShare(
            Expense expense,
            AppUser participant
    );

}