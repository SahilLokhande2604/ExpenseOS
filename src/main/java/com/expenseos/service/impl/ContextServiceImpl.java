package com.expenseos.service.impl;

import com.expenseos.dto.response.context.PersonalContextResponse;
import com.expenseos.entity.AppUser;
import com.expenseos.entity.FinancialContext;
import com.expenseos.enums.ContextStatus;
import com.expenseos.enums.ContextType;
import com.expenseos.exception.ResourceNotFoundException;
import com.expenseos.repository.FinancialContextRepository;
import com.expenseos.security.SecurityUtils;
import com.expenseos.service.ContextInitializationService;
import com.expenseos.service.ContextService;
import com.expenseos.service.UserResolverService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ContextServiceImpl implements ContextService {

    private final FinancialContextRepository financialContextRepository;
    private final UserResolverService userResolverService;

    @Override
    public PersonalContextResponse getPersonalContext() {

        FinancialContext context = getPersonalContextEntity();

        return PersonalContextResponse.builder()
                .contextId(context.getContextId())
                .contextName(context.getContextName())
                .currencyCode(context.getCurrency().getCurrencyCode())
                .build();
    }

    @Override
    public FinancialContext getPersonalContextEntity() {

        AppUser currentUser = userResolverService.getRegisteredUser(
                SecurityUtils.getCurrentUserId()
        );

        String userId = currentUser.getUserId();


        return financialContextRepository
                .findByCreatedBy_UserIdAndContextTypeAndContextStatus(
                        userId,
                        ContextType.PERSONAL,
                        ContextStatus.ACTIVE
                )
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Personal context not found."
                        ));
    }
}