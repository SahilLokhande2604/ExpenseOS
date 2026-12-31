package com.expenseos.validation.validator.impl;

import com.expenseos.dto.request.expense.CreateExpenseRequest;
import com.expenseos.dto.request.expense.ExpenseShareRequest;
import com.expenseos.dto.request.expense.UpdateExpenseRequest;
import com.expenseos.entity.*;
import com.expenseos.enums.ExpenseStatus;
import com.expenseos.enums.MembershipStatus;
import com.expenseos.exception.BadRequestException;
import com.expenseos.exception.context.ContextAccessDeniedException;
import com.expenseos.exception.expense.*;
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
    public void validateCreate(
            CreateExpenseRequest request,
            FinancialContext context,
            AppUser currentUser,
            AppUser payer,
            Category category) {

        Set<String> activeMemberIds =
                contextMemberService.getActiveMemberIds(
                        context.getContextId()
                );

        validateActiveMember(
                currentUser.getUserId(),
                activeMemberIds
        );

        validateDuplicateParticipants(
                request.getShares()
        );

        validateParticipants(
                request.getShares(),
                activeMemberIds
        );

        validatePayer(
                payer.getUserId(),
                activeMemberIds
        );

        validateCategory(
                category
        );

        validateShareAmount(
                request.getTotalAmount(),
                request.getShares()
        );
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

    private void validateActiveMember(
            String userId,
            Set<String> activeMemberIds) {

        if (!activeMemberIds.contains(userId)) {
            throw new ContextAccessDeniedException();
        }
    }

    @Override
    public void validateGroupAccess(
            FinancialContext context,
            AppUser currentUser) {

        Set<String> activeMemberIds =
                contextMemberService.getActiveMemberIds(
                        context.getContextId()
                );

        validateActiveMember(
                currentUser.getUserId(),
                activeMemberIds
        );
    }

    @Override
    public void validateUpdate(
            Expense expense,
            UpdateExpenseRequest request,
            FinancialContext context,
            AppUser currentUser,
            AppUser payer,
            Category category) {

        if (expense.getExpenseStatus() != ExpenseStatus.ACTIVE) {
            throw new ExpenseNotFoundException("Expense is not active and cannot be updated.");
        }

        validateCreate(
                CreateExpenseRequest.builder()
                        .categoryId(request.getCategoryId())
                        .title(request.getTitle())
                        .description(request.getDescription())
                        .totalAmount(request.getTotalAmount())
                        .paidByUserId(request.getPaidByUserId())
                        .expenseDate(request.getExpenseDate())
                        .shares(request.getShares())
                        .build(),
                context,
                currentUser,
                payer,
                category
        );
    }

    @Override
    public void validateDelete(
            Expense expense,
            FinancialContext context,
            AppUser currentUser) {

        if (expense.getExpenseStatus() != ExpenseStatus.ACTIVE) {
            throw new BadRequestException(
                    "Expense is already deleted."
            );
        }

        Set<String> activeMemberIds =
                contextMemberService.getActiveMemberIds(
                        context.getContextId()
                );

        validateActiveMember(
                currentUser.getUserId(),
                activeMemberIds
        );
    }

}