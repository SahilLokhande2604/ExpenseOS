package com.expenseos.service.impl;

import com.expenseos.dto.request.personalexpense.CreatePersonalExpenseRequest;
import com.expenseos.dto.request.personalexpense.UpdatePersonalExpenseRequest;
import com.expenseos.dto.response.personalexpense.PersonalExpenseListResponse;
import com.expenseos.dto.response.personalexpense.PersonalExpenseResponse;
import com.expenseos.entity.AppUser;
import com.expenseos.entity.Category;
import com.expenseos.entity.Expense;
import com.expenseos.entity.ExpenseShare;
import com.expenseos.entity.FinancialContext;
import com.expenseos.enums.ContextType;
import com.expenseos.enums.ExpenseShareStatus;
import com.expenseos.enums.ExpenseStatus;
import com.expenseos.exception.BadRequestException;
import com.expenseos.mapper.ExpenseMapper;
import com.expenseos.mapper.ExpenseShareMapper;
import com.expenseos.mapper.PersonalExpenseMapper;
import com.expenseos.repository.ExpenseRepository;
import com.expenseos.repository.ExpenseShareRepository;
import com.expenseos.security.SecurityUtils;
import com.expenseos.service.CategoryResolverService;
import com.expenseos.service.ContextService;
import com.expenseos.service.ExpenseResolverService;
import com.expenseos.service.PersonalExpenseService;
import com.expenseos.service.UserResolverService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PersonalExpenseServiceImpl
        implements PersonalExpenseService {

    private final ExpenseRepository expenseRepository;

    private final ExpenseShareRepository expenseShareRepository;

    private final ExpenseMapper expenseMapper;

    private final ExpenseShareMapper expenseShareMapper;

    private final PersonalExpenseMapper personalExpenseMapper;

    private final ContextService contextService;

    private final UserResolverService userResolverService;

    private final CategoryResolverService categoryResolverService;

    private final ExpenseResolverService expenseResolverService;


    @Override
    public PersonalExpenseResponse createExpense(
            CreatePersonalExpenseRequest request
    ) {

        AppUser currentUser = getCurrentUser();

        FinancialContext context = getPersonalContext();

        Category category = getCategory(
                request.getCategoryId()
        );

        Expense expense = saveExpense(
                request,
                context,
                currentUser,
                category
        );

        saveExpenseShare(
                expense,
                currentUser
        );

        return personalExpenseMapper.toResponse(
                expense
        );

    }

    @Override
    @Transactional(readOnly = true)
    public PersonalExpenseResponse getExpense(
            String expenseId
    ) {

        Expense expense =
                expenseResolverService.getActiveExpense(
                        expenseId
                );

        validatePersonalExpense(
                expense
        );

        return personalExpenseMapper.toResponse(
                expense
        );

    }

    @Override
    @Transactional(readOnly = true)
    public List<PersonalExpenseListResponse> getAllExpenses() {

        FinancialContext context =
                getPersonalContext();

        List<Expense> expenses =
                expenseRepository
                        .findAllByContextContextIdAndExpenseStatusOrderByExpenseDateDescCreatedAtDesc(
                                context.getContextId(),
                                ExpenseStatus.ACTIVE
                        );

        return expenses.stream()
                .map(personalExpenseMapper::toListResponse)
                .toList();

    }

    @Override
    public PersonalExpenseResponse updateExpense(
            String expenseId,
            UpdatePersonalExpenseRequest request
    ) {

        Expense expense =
                expenseResolverService.getActiveExpense(
                        expenseId
                );

        validatePersonalExpense(
                expense
        );

        Category category =
                getCategory(
                        request.getCategoryId()
                );

        updateExpense(
                expense,
                request,
                getCurrentUser(),
                category
        );

        updateExpenseShare(
                expense
        );

        return personalExpenseMapper.toResponse(
                expense
        );
    }

    @Override
    public void deleteExpense(
            String expenseId
    ) {

        Expense expense =
                expenseResolverService.getActiveExpense(
                        expenseId
                );

        validatePersonalExpense(
                expense
        );

        markShareDeleted(
                expense
        );

        markExpenseDeleted(
                expense
        );
    }


    private AppUser getCurrentUser() {

        return userResolverService.getRegisteredUser(
                SecurityUtils.getCurrentUserId()
        );

    }

    private FinancialContext getPersonalContext() {

        return contextService.getPersonalContextEntity();

    }

    private Category getCategory(
            String categoryId
    ) {

        if (categoryId == null) {
            return null;
        }

        return categoryResolverService.getCategory(
                categoryId
        );

    }

    private void validatePersonalExpense(
            Expense expense
    ){

        if (expense.getContext()
                .getContextType() != ContextType.PERSONAL) {

            throw new BadRequestException(
                    "Expense does not belong to personal context."
            );
        }

        String currentUserId =
                SecurityUtils.getCurrentUserId();

        if (!expense.getCreatedBy()
                .getUserId()
                .equals(currentUserId)) {

            throw new BadRequestException(
                    "You are not allowed to access this expense."
            );
        }

    }

    private Expense saveExpense(
            CreatePersonalExpenseRequest request,
            FinancialContext context,
            AppUser currentUser,
            Category category
    ) {

        Expense expense =
                expenseMapper.toExpense(
                        request,
                        context,
                        currentUser,
                        currentUser,
                        category
                );

        return expenseRepository.save(
                expense
        );

    }

    private ExpenseShare saveExpenseShare(
            Expense expense,
            AppUser currentUser
    ) {

        ExpenseShare expenseShare =
                expenseShareMapper.toExpenseShare(
                        expense,
                        currentUser
                );

        return expenseShareRepository.save(
                expenseShare
        );

    }

    private void updateExpense(
            Expense expense,
            UpdatePersonalExpenseRequest request,
            AppUser payer,
            Category category
    ) {

        expenseMapper.updateExpense(
                expense,
                request,
                payer,
                category
        );

        expenseRepository.save(
                expense
        );

    }

    private void updateExpenseShare(
            Expense expense
    ) {

        ExpenseShare share =
                expenseShareRepository
                        .findByExpenseAndShareStatus(
                                expense,
                                ExpenseShareStatus.ACTIVE
                        )
                        .stream()
                        .findFirst()
                        .orElseThrow(() ->
                                new BadRequestException(
                                        "Expense share not found."
                                ));

        share.setOwedAmount(
                expense.getTotalAmount()
        );

        expenseShareRepository.save(
                share
        );

    }

    private void markExpenseDeleted(
            Expense expense
    ) {

        expense.setExpenseStatus(
                ExpenseStatus.DELETED
        );

        expense.setUpdatedAt(
                LocalDateTime.now()
        );

        expenseRepository.save(
                expense
        );

    }

    private void markShareDeleted(
            Expense expense
    ) {

        ExpenseShare share =
                expenseShareRepository
                        .findByExpenseAndShareStatus(
                                expense,
                                ExpenseShareStatus.ACTIVE
                        )
                        .stream()
                        .findFirst()
                        .orElseThrow(() ->
                                new BadRequestException(
                                        "Expense share not found."
                                ));

        share.setShareStatus(
                ExpenseShareStatus.DELETED
        );

        expenseShareRepository.save(
                share
        );

    }

}