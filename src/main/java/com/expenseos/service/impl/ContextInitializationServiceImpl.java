package com.expenseos.service.impl;

import com.expenseos.entity.AppUser;
import com.expenseos.entity.ContextMember;
import com.expenseos.entity.ContextMemberId;
import com.expenseos.entity.Currency;
import com.expenseos.entity.FinancialContext;
import com.expenseos.enums.ContextMemberRole;
import com.expenseos.enums.ContextStatus;
import com.expenseos.enums.ContextType;
import com.expenseos.enums.MembershipStatus;
import com.expenseos.repository.ContextMemberRepository;
import com.expenseos.repository.CurrencyRepository;
import com.expenseos.repository.FinancialContextRepository;
import com.expenseos.service.ContextInitializationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class ContextInitializationServiceImpl implements ContextInitializationService {

    private final FinancialContextRepository financialContextRepository;
    private final ContextMemberRepository contextMemberRepository;
    private final CurrencyRepository currencyRepository;

    @Override
    public void createPersonalContext(AppUser user) {

        boolean exists =
                financialContextRepository
                        .existsByCreatedBy_UserIdAndContextTypeAndContextStatus(
                                user.getUserId(),
                                ContextType.PERSONAL,
                                ContextStatus.ACTIVE
                        );

        if (exists) {
            return;
        }

        Currency currency = currencyRepository.findById("INR")
                .orElseThrow(() -> new RuntimeException("Default currency not found."));

        FinancialContext context = FinancialContext.builder()
                .contextId(UUID.randomUUID().toString())
                .contextName("Personal")
                .description("Personal Expense Context")
                .contextType(ContextType.PERSONAL)
                .currency(currency)
                .createdBy(user)
                .contextStatus(ContextStatus.ACTIVE)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        financialContextRepository.save(context);

        ContextMember member = ContextMember.builder()
                .id(new ContextMemberId(
                        context.getContextId(),
                        user.getUserId()
                ))
                .context(context)
                .user(user)
                .aliasName(user.getDisplayName())
                .role(ContextMemberRole.ADMIN)
                .membershipStatus(MembershipStatus.ACTIVE)
                .addedBy(user)
                .joinedAt(LocalDateTime.now())
                .build();

        contextMemberRepository.save(member);
    }
}