package com.expenseos.mapper;

import com.expenseos.dto.response.personalexpense.PersonalExpenseListResponse;
import com.expenseos.dto.response.personalexpense.PersonalExpenseResponse;
import com.expenseos.entity.Expense;

public interface PersonalExpenseMapper {

    PersonalExpenseResponse toResponse(
            Expense expense
    );

    PersonalExpenseListResponse toListResponse(
            Expense expense
    );

}