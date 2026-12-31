package com.expenseos.service.impl;

import com.expenseos.dto.request.expense.CreateExpenseRequest;
import com.expenseos.dto.request.expense.ExpenseShareRequest;
import com.expenseos.dto.request.expense.UpdateExpenseRequest;
import com.expenseos.dto.response.expense.ExpenseResponse;
import com.expenseos.entity.*;
import com.expenseos.enums.ExpenseShareStatus;
import com.expenseos.enums.ExpenseStatus;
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

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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

    private final ExpenseResolverService expenseResolverService;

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
                ledgerService.saveLedgerEntries(
                        ledgerService.createExpenseLedgerEntries(
                                expense,
                                expenseShares
                        )
                );

        netBalanceService.applyLedgerEntries(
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

    @Override
    @Transactional(readOnly = true)
    public ExpenseResponse getExpense(
            String expenseId) {

        Expense expense =
                expenseResolverService.getExpense(
                        expenseId
                );

        List<ExpenseShare> shares =
                expenseShareRepository.findByExpenseAndShareStatus(
                        expense,
                        ExpenseShareStatus.ACTIVE
                );

        Map<String, String> aliasNames =
                contextMemberService.getAliasNames(
                        expense.getContext().getContextId()
                );

        return expenseMapper.toExpenseResponse(
                expense,
                shares,
                aliasNames
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<ExpenseResponse> getExpenses(
            String contextId) {

        FinancialContext context =
                groupResolverService.getGroup(
                        contextId
                );

        AppUser currentUser =
                getCurrentUser();

        expenseValidator.validateGroupAccess(
                context,
                currentUser
        );

        List<Expense> expenses =
                expenseRepository
                        .findByContextAndExpenseStatusOrderByExpenseDateDescCreatedAtDesc(
                                context,
                                ExpenseStatus.ACTIVE
                        );

        if (expenses.isEmpty()) {
            return List.of();
        }

        List<ExpenseShare> allShares =
                expenseShareRepository.findByExpenseInAndShareStatus(
                        expenses,
                        ExpenseShareStatus.ACTIVE
                );

        Map<String, List<ExpenseShare>> expenseShareMap =
                allShares.stream()
                        .collect(Collectors.groupingBy(
                                share -> share.getExpense()
                                        .getExpenseId()
                        ));

        Map<String, String> aliasNames =
                contextMemberService.getAliasNames(
                        contextId
                );

        return expenses.stream()
                .map(expense ->
                        expenseMapper.toExpenseResponse(
                                expense,
                                expenseShareMap.getOrDefault(
                                        expense.getExpenseId(),
                                        List.of()
                                ),
                                aliasNames
                        )
                )
                .toList();
    }

    @Override
    public ExpenseResponse updateExpense(
            String expenseId,
            UpdateExpenseRequest request) {

        AppUser currentUser = getCurrentUser();

        Expense expense =
                expenseResolverService.getActiveExpense(
                        expenseId
                );

        FinancialContext context =
                expense.getContext();

        AppUser payer =
                getPayer(
                        request.getPaidByUserId()
                );

        Category category =
                getCategory(
                        request.getCategoryId()
                );

        expenseValidator.validateUpdate(
                expense,
                request,
                context,
                currentUser,
                payer,
                category
        );

        /*
         * Reverse previous ledger impact.
         */
        List<LedgerEntry> reversalEntries =
                ledgerService.reverseExpenseLedgerEntries(
                        expenseId
                );

        netBalanceService.applyLedgerEntries(
                reversalEntries
        );

        /*
         * Update expense.
         */
        updateExpenseEntity(
                expense,
                request,
                payer,
                category
        );

        expenseRepository.save(
                expense
        );

        /*
         * Replace shares.
         */
        deactivateExpenseShares(expense);

        List<ExpenseShare> expenseShares =
                saveExpenseShares(
                        expense,
                        request.getShares(),
                        context.getContextId()
                );

        /*
         * Create new ledger entries.
         */
        List<LedgerEntry> ledgerEntries =
                ledgerService.saveLedgerEntries(
                        ledgerService.createExpenseLedgerEntries(
                                expense,
                                expenseShares
                        )
                );

        netBalanceService.applyLedgerEntries(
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

    private Expense getExpenseById(
            String expenseId) {

        return expenseResolverService
                .getActiveExpense(
                        expenseId
                );

    }

    private void updateExpenseEntity(
            Expense expense,
            UpdateExpenseRequest request,
            AppUser payer,
            Category category) {

        expense.setTitle(
                request.getTitle()
        );

        expense.setDescription(
                request.getDescription()
        );

        expense.setTotalAmount(
                request.getTotalAmount()
        );

        expense.setExpenseDate(
                request.getExpenseDate()
        );

        expense.setPaidBy(
                payer
        );

        expense.setCategory(
                category
        );

        expense.setUpdatedAt(LocalDateTime.now());

    }

    private void deactivateExpenseShares(
            Expense expense) {

        List<ExpenseShare> shares =
                expenseShareRepository.findByExpenseAndShareStatus(
                        expense,
                        ExpenseShareStatus.ACTIVE
                );

        shares.forEach(share ->
                share.setShareStatus(
                        ExpenseShareStatus.DELETED
                ));

        expenseShareRepository.saveAll(shares);
    }

    @Override
    @Transactional
    public void deleteExpense(
            String expenseId) {

        AppUser currentUser =
                getCurrentUser();

        Expense expense =
                expenseResolverService.getActiveExpense(
                        expenseId
                );

        expenseValidator.validateDelete(
                expense,
                expense.getContext(),
                currentUser
        );

        List<LedgerEntry> reversalEntries =
                ledgerService.reverseExpenseLedgerEntries(
                        expenseId
                );

        netBalanceService.applyLedgerEntries(
                reversalEntries
        );

        markSharesDeleted(
                expense
        );

        markExpenseDeleted(
                expense
        );
    }

    private void markExpenseDeleted(
            Expense expense) {

        expense.setExpenseStatus(
                ExpenseStatus.DELETED
        );

        expense.setUpdatedAt(
                LocalDateTime.now()
        );

        expenseRepository.save(expense);
    }

    private void markSharesDeleted(
            Expense expense) {

        List<ExpenseShare> shares =
                expenseShareRepository
                        .findByExpenseAndShareStatus(
                                expense,
                                ExpenseShareStatus.ACTIVE
                        );

        shares.forEach(share ->
                share.setShareStatus(
                        ExpenseShareStatus.DELETED
                ));

        expenseShareRepository.saveAll(shares);
    }
}