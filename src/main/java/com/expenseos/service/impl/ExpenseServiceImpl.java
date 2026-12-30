package com.expenseos.service.impl;

import com.expenseos.dto.request.expense.CreateExpenseRequest;
import com.expenseos.dto.request.expense.ExpenseShareRequest;
import com.expenseos.dto.response.expense.ExpenseResponse;
import com.expenseos.entity.*;
import com.expenseos.mapper.ExpenseMapper;
import com.expenseos.mapper.ExpenseShareMapper;
import com.expenseos.repository.ExpenseRepository;
import com.expenseos.repository.ExpenseShareRepository;
import com.expenseos.security.SecurityUtils;
import com.expenseos.service.*;
import com.expenseos.validation.validator.ExpenseValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Transactional
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final ExpenseShareRepository expenseShareRepository;

    private final ExpenseMapper expenseMapper;
    private final ExpenseShareMapper expenseShareMapper;

    private final ExpenseValidator expenseValidator;

    private final UserResolverService userResolverService;
    private final GroupResolverService groupResolverService;
    private final CategoryResolverService categoryResolverService;
    private final ContextMemberService contextMemberService;

    private final LedgerService ledgerService;

    private final NetBalanceService netBalanceService;

    @Override
    public ExpenseResponse createExpense(CreateExpenseRequest request) {

        AppUser currentUser = getCurrentUser();

        FinancialContext context = getContext(request.getContextId());

        AppUser payer = getPayer(request.getPaidByUserId());

        Category category = getCategory(request.getCategoryId());

        expenseValidator.validateCreate(
                request,
                context,
                currentUser,
                payer,
                category
        );

        Expense expense = saveExpense(
                request,
                context,
                payer,
                currentUser,
                category
        );

        List<ExpenseShare> expenseShares =
                saveExpenseShares(
                        expense,
                        request.getShares(),
                        context.getContextId()
                );

        List<LedgerEntry> ledgerEntries =
                ledgerService.createExpenseLedgerEntries(
                        expense,
                        expenseShares
                );

        netBalanceService.updateBalances(
                ledgerEntries
        );

        Map<String, String> aliasNames =
                contextMemberService.getAliasNames(
                        context.getContextId()
                );

        return expenseMapper.toExpenseResponse(
                expense,
                expenseShares,
                aliasNames
        );
    }

    private AppUser getCurrentUser() {

        return userResolverService.getRegisteredUser(
                SecurityUtils.getCurrentUserId()
        );

    }

    private FinancialContext getContext(
            String contextId) {

        return groupResolverService.getGroup(
                contextId
        );

    }

    private AppUser getPayer(
            String payerUserId) {

        return userResolverService.getRegisteredUser(
                payerUserId
        );

    }

    private Category getCategory(
            String categoryId) {

        if (categoryId == null) {
            return null;
        }

        return categoryResolverService.getCategory(
                categoryId
        );

    }

    private Expense saveExpense(
            CreateExpenseRequest request,
            FinancialContext context,
            AppUser payer,
            AppUser currentUser,
            Category category) {

        Expense expense = expenseMapper.toExpense(
                request,
                context,
                payer,
                currentUser,
                category
        );

        return expenseRepository.save(expense);

    }

    private List<ExpenseShare> saveExpenseShares(
            Expense expense,
            List<ExpenseShareRequest> shareRequests,
            String contextId) {

        Map<String, AppUser> activeUsers =
                contextMemberService.getActiveUsers(contextId);

        Map<String, ContextMember> activeMembers =
                contextMemberService.getActiveContextMembers(contextId);

        List<ExpenseShare> expenseShares = new ArrayList<>();

        for (ExpenseShareRequest request : shareRequests) {

            AppUser participant =
                    activeUsers.get(request.getUserId());

            expenseShares.add(
                    expenseShareMapper.toExpenseShare(
                            expense,
                            participant,
                            request
                    )
            );
        }

        return expenseShareRepository.saveAll(expenseShares);
    }

}