package com.expenseos.mapper.impl;

import com.expenseos.dto.response.personalexpense.PersonalExpenseListResponse;
import com.expenseos.dto.response.personalexpense.PersonalExpenseResponse;
import com.expenseos.entity.Expense;
import com.expenseos.mapper.PersonalExpenseMapper;
import org.springframework.stereotype.Component;

@Component
public class PersonalExpenseMapperImpl
        implements PersonalExpenseMapper {

    @Override
    public PersonalExpenseResponse toResponse(
            Expense expense
    ) {

        return PersonalExpenseResponse.builder()
                .expenseId(
                        expense.getExpenseId()
                )
                .title(
                        expense.getTitle()
                )
                .description(
                        expense.getDescription()
                )
                .amount(
                        expense.getTotalAmount()
                )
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
                .expenseDate(
                        expense.getExpenseDate()
                )
                .createdAt(
                        expense.getCreatedAt()
                )
                .updatedAt(
                        expense.getUpdatedAt()
                )
                .build();

    }

    @Override
    public PersonalExpenseListResponse toListResponse(
            Expense expense
    ) {

        return PersonalExpenseListResponse.builder()
                .expenseId(
                        expense.getExpenseId()
                )
                .title(
                        expense.getTitle()
                )
                .amount(
                        expense.getTotalAmount()
                )
                .categoryName(
                        expense.getCategory() != null
                                ? expense.getCategory().getCategoryName()
                                : null
                )
                .expenseDate(
                        expense.getExpenseDate()
                )
                .build();

    }

}