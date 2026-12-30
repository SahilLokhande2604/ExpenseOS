package com.expenseos.validation.validator.impl;

import com.expenseos.dto.request.expense.CreateExpenseRequest;
import com.expenseos.dto.request.expense.ExpenseShareRequest;
import com.expenseos.entity.AppUser;
import com.expenseos.entity.Category;
import com.expenseos.entity.FinancialContext;
import com.expenseos.exception.context.ContextAccessDeniedException;
import com.expenseos.exception.expense.DuplicateExpenseParticipantException;
import com.expenseos.exception.expense.ExpenseParticipantNotInContextException;
import com.expenseos.exception.expense.InvalidExpensePayerException;
import com.expenseos.exception.expense.InvalidExpenseShareException;
import com.expenseos.service.ContextMemberService;
import com.expenseos.validation.validator.ExpenseValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class ExpenseValidatorImpl implements ExpenseValidator {

    private final ContextMemberService contextMemberService;

    @Override
    public void validateCreate(CreateExpenseRequest request,
                               FinancialContext context,
                               AppUser currentUser,
                               AppUser payer,
                               Category category) {

        Set<String> activeMemberIds =
                contextMemberService.getActiveMemberIds(
                        context.getContextId()
                );

        validateCurrentUser(
                currentUser.getUserId(),
                activeMemberIds
        );

        validatePayer(
                payer.getUserId(),
                activeMemberIds
        );

        validateCategory(category);

        validateDuplicateParticipants(
                request.getShares()
        );

        validateParticipants(
                request.getShares(),
                activeMemberIds
        );

        validateShareAmount(
                request.getTotalAmount(),
                request.getShares()
        );
    }

    private void validateCurrentUser(
            String currentUserId,
            Set<String> activeMemberIds) {

        if (!activeMemberIds.contains(currentUserId)) {
            throw new ContextAccessDeniedException();
        }
    }

    private void validatePayer(
            String payerId,
            Set<String> activeMemberIds) {

        if (!activeMemberIds.contains(payerId)) {
            throw new InvalidExpensePayerException();
        }
    }

    private void validateCategory(Category category) {

        // Reserved for future validations.
        // Example:
        // - Archived category
        // - Disabled category
        // - Category belongs to another user
    }

    private void validateDuplicateParticipants(
            List<ExpenseShareRequest> expenseShares) {

        Set<String> participantIds = new HashSet<>();

        for (ExpenseShareRequest share : expenseShares) {

            if (!participantIds.add(share.getUserId())) {
                throw new DuplicateExpenseParticipantException();
            }
        }
    }

    private void validateParticipants(
            List<ExpenseShareRequest> expenseShares,
            Set<String> activeMemberIds) {

        for (ExpenseShareRequest share : expenseShares) {

            if (!activeMemberIds.contains(share.getUserId())) {
                throw new ExpenseParticipantNotInContextException();
            }
        }
    }

    private void validateShareAmount(
            BigDecimal totalAmount,
            List<ExpenseShareRequest> expenseShares) {

        BigDecimal totalShare = expenseShares.stream()
                .map(ExpenseShareRequest::getOwedAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        if (totalShare.compareTo(totalAmount) != 0) {
            throw new InvalidExpenseShareException();
        }
    }

}