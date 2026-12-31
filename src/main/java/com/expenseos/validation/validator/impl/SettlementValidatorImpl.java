package com.expenseos.validation.validator.impl;

import com.expenseos.dto.request.settlement.CreateSettlementRequest;
import com.expenseos.entity.AppUser;
import com.expenseos.entity.FinancialContext;
import com.expenseos.entity.NetBalance;
import com.expenseos.enums.ContextStatus;
import com.expenseos.enums.MembershipStatus;
import com.expenseos.exception.ValidationException;
import com.expenseos.repository.ContextMemberRepository;
import com.expenseos.service.NetBalanceService;
import com.expenseos.validation.validator.SettlementValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class SettlementValidatorImpl
        implements SettlementValidator {

    private final ContextMemberRepository contextMemberRepository;
    private final NetBalanceService netBalanceService;

    @Override
    public void validateCreateSettlement(
            CreateSettlementRequest request,
            FinancialContext context,
            AppUser paidBy,
            AppUser paidTo) {

        validateContext(context);

        validateDifferentUsers(
                paidBy,
                paidTo
        );

        validateMembership(
                context.getContextId(),
                paidBy.getUserId()
        );

        validateMembership(
                context.getContextId(),
                paidTo.getUserId()
        );

        validateOutstandingBalance(
                request,
                context,
                paidBy,
                paidTo
        );
    }

    private void validateContext(
            FinancialContext context) {

        if (context.getContextStatus() != ContextStatus.ACTIVE) {

            throw new ValidationException(
                    "Settlement can only be created for an active context."
            );
        }
    }

    private void validateDifferentUsers(
            AppUser paidBy,
            AppUser paidTo) {

        if (paidBy.getUserId().equals(
                paidTo.getUserId())) {

            throw new ValidationException(
                    "Paid by and paid to users cannot be the same."
            );
        }
    }

    private void validateMembership(
            String contextId,
            String userId) {

        boolean exists =
                contextMemberRepository
                        .existsByContextContextIdAndUserUserIdAndMembershipStatus(
                                contextId,
                                userId,
                                MembershipStatus.ACTIVE
                        );

        if (!exists) {

            throw new ValidationException(
                    "User does not belong to this group."
            );
        }
    }

    private void validateOutstandingBalance(
            CreateSettlementRequest request,
            FinancialContext context,
            AppUser paidBy,
            AppUser paidTo) {

        if (request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {

            throw new ValidationException(
                    "Settlement amount must be greater than zero."
            );
        }

        NetBalance payerBalance =
                netBalanceService.getNetBalance(
                        context.getContextId(),
                        paidBy.getUserId()
                );

        NetBalance receiverBalance =
                netBalanceService.getNetBalance(
                        context.getContextId(),
                        paidTo.getUserId()
                );

        /*
         * Payer must owe money.
         */
        if (payerBalance.getBalance()
                .compareTo(BigDecimal.ZERO) >= 0) {

            throw new ValidationException(
                    "Payer has no outstanding payable balance."
            );
        }

        /*
         * Receiver must be owed money.
         */
        if (receiverBalance.getBalance()
                .compareTo(BigDecimal.ZERO) <= 0) {

            throw new ValidationException(
                    "Receiver has no outstanding receivable balance."
            );
        }

        BigDecimal payerOutstanding =
                payerBalance.getBalance().abs();

        if (request.getAmount()
                .compareTo(payerOutstanding) > 0) {

            throw new ValidationException(
                    "Settlement amount exceeds payer's outstanding balance."
            );
        }

        BigDecimal receiverOutstanding =
                receiverBalance.getBalance();

        if (request.getAmount()
                .compareTo(receiverOutstanding) > 0) {

            throw new ValidationException(
                    "Settlement amount exceeds receiver's outstanding balance."
            );
        }
    }

}