package com.expenseos.service;

import com.expenseos.dto.request.personalexpense.CreatePersonalExpenseRequest;
import com.expenseos.dto.request.personalexpense.UpdatePersonalExpenseRequest;
import com.expenseos.dto.response.personalexpense.PersonalExpenseListResponse;
import com.expenseos.dto.response.personalexpense.PersonalExpenseResponse;

import java.util.List;

public interface PersonalExpenseService {

    PersonalExpenseResponse createExpense(
            CreatePersonalExpenseRequest request
    );

    PersonalExpenseResponse updateExpense(
            String expenseId,
            UpdatePersonalExpenseRequest request
    );

    void deleteExpense(
            String expenseId
    );

    PersonalExpenseResponse getExpense(
            String expenseId
    );

    List<PersonalExpenseListResponse> getAllExpenses();

}