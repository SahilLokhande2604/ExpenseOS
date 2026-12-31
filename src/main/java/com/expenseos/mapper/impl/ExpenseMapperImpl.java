package com.expenseos.mapper.impl;

import com.expenseos.dto.request.expense.CreateExpenseRequest;
import com.expenseos.dto.response.expense.ExpenseResponse;
import com.expenseos.entity.*;
import com.expenseos.enums.ExpenseStatus;
import com.expenseos.mapper.ExpenseMapper;
import com.expenseos.mapper.ExpenseShareMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ExpenseMapperImpl implements ExpenseMapper {

    private final ExpenseShareMapper expenseShareMapper;

    @Override
    public Expense toExpense(
            CreateExpenseRequest request,
            FinancialContext context,
            AppUser payer,
            AppUser createdBy,
            Category category) {

        Expense expense = new Expense();

        expense.setExpenseId(UUID.randomUUID().toString());
        expense.setContext(context);
        expense.setTitle(request.getTitle());
        expense.setDescription(request.getDescription());
        expense.setCategory(category);
        expense.setTotalAmount(request.getTotalAmount());
        expense.setPaidBy(payer);
        expense.setCreatedBy(createdBy);
        expense.setExpenseDate(request.getExpenseDate());
        expense.setCreatedAt(LocalDateTime.now());
        expense.setUpdatedAt(expense.getUpdatedAt());
        expense.setExpenseStatus(
                ExpenseStatus.ACTIVE
        );

        return expense;
    }

    @Override
    public ExpenseResponse toExpenseResponse(
            Expense expense,
            List<ExpenseShare> shares,
            Map<String, String> aliasNames) {

        return ExpenseResponse.builder()
                .expenseId(expense.getExpenseId())

                .contextId(expense.getContext().getContextId())

                .title(expense.getTitle())

                .description(expense.getDescription())

                .totalAmount(expense.getTotalAmount())

                .expenseDate(expense.getExpenseDate())

                .categoryId(
                        expense.getCategory() != null
                                ? expense.getCategory().getCategoryId()
                                : null
                )

                .categoryName(
                        expense.getCategory() != null
                                ? expense.getCategory().getCategoryName()
                                : null
                )

                .paidByUserId(
                        expense.getPaidBy().getUserId()
                )

                .paidByDisplayName(
                        getAliasName(
                                expense.getPaidBy().getUserId(),
                                aliasNames
                        )
                )

                .createdByUserId(
                        expense.getCreatedBy().getUserId()
                )

                .createdByDisplayName(
                        getAliasName(
                                expense.getCreatedBy().getUserId(),
                                aliasNames
                        )
                )

                .createdAt(
                        expense.getCreatedAt()
                )

                .shares(
                        shares.stream()
                                .map(share ->
                                        expenseShareMapper.toExpenseShareResponse(
                                                share,
                                                getAliasName(
                                                        share.getUser().getUserId(),
                                                        aliasNames
                                                )
                                        )
                                )
                                .toList()
                )

                .build();
    }

    private String getAliasName(
            String userId,
            Map<String, String> aliasNames) {

        return aliasNames.get(userId);
    }
}