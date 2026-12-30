package com.expenseos.mapper.impl;

import com.expenseos.dto.request.expense.ExpenseShareRequest;
import com.expenseos.dto.response.expense.ExpenseShareResponse;
import com.expenseos.entity.AppUser;
import com.expenseos.entity.ContextMember;
import com.expenseos.entity.Expense;
import com.expenseos.entity.ExpenseShare;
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

        ExpenseShare share = new ExpenseShare();

        share.setExpense(expense);
        share.setUser(participant);
        share.setOwedAmount(request.getOwedAmount());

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

}