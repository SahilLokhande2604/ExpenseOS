package com.expenseos.mapper.impl;

import com.expenseos.dto.request.expense.ExpenseShareRequest;
import com.expenseos.dto.response.expense.ExpenseShareResponse;
import com.expenseos.entity.*;
import com.expenseos.enums.ExpenseShareStatus;
import com.expenseos.mapper.ExpenseShareMapper;
import org.springframework.stereotype.Component;

@Component
public class ExpenseShareMapperImpl
        implements ExpenseShareMapper {

    @Override
    public ExpenseShare toExpenseShare(
            Expense expense,
            AppUser participant,
            ExpenseShareRequest request) {

        ExpenseShareId id =
                ExpenseShareId.builder()
                        .expenseId(expense.getExpenseId())
                        .userId(participant.getUserId())
                        .build();

        ExpenseShare share =
                ExpenseShare.builder()
                        .expenseShareId(id)
                        .expense(expense)
                        .user(participant)
                        .owedAmount(request.getOwedAmount())
                        .shareStatus(ExpenseShareStatus.ACTIVE)
                        .build();

        return share;
    }

    @Override
    public ExpenseShareResponse toExpenseShareResponse(
            ExpenseShare expenseShare,
            String aliasName) {

        return ExpenseShareResponse.builder()
                .userId(expenseShare.getUser().getUserId())
                .displayName(aliasName)
                .owedAmount(expenseShare.getOwedAmount())
                .build();

    }

    @Override
    public ExpenseShare toExpenseShare(
            Expense expense,
            AppUser participant
    ) {

        ExpenseShareId id = ExpenseShareId.builder()
                .expenseId(expense.getExpenseId())
                .userId(participant.getUserId())
                .build();

        return ExpenseShare.builder()
                .expenseShareId(id)
                .expense(expense)
                .user(participant)
                .owedAmount(expense.getTotalAmount())
                .shareStatus(ExpenseShareStatus.ACTIVE)
                .build();
    }

}