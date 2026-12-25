package com.expenseos.service.impl;

import com.expenseos.dto.request.group.CreateGroupMemberRequest;
import com.expenseos.dto.request.group.CreateGroupRequest;
import com.expenseos.dto.response.group.GroupResponse;
import com.expenseos.entity.AppUser;
import com.expenseos.entity.ContextMember;
import com.expenseos.entity.Currency;
import com.expenseos.entity.FinancialContext;
import com.expenseos.exception.ResourceNotFoundException;
import com.expenseos.mapper.ContextMemberMapper;
import com.expenseos.mapper.FinancialContextMapper;
import com.expenseos.repository.ContextMemberRepository;
import com.expenseos.repository.CurrencyRepository;
import com.expenseos.repository.FinancialContextRepository;
import com.expenseos.security.SecurityUtils;
import com.expenseos.service.GroupService;
import com.expenseos.service.UserResolverService;
import com.expenseos.validation.validator.GroupValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class GroupServiceImpl implements GroupService {

    private final FinancialContextRepository financialContextRepository;

    private final ContextMemberRepository contextMemberRepository;

    private final UserResolverService userResolverService;

    private final FinancialContextMapper financialContextMapper;

    private final ContextMemberMapper contextMemberMapper;

    private final GroupValidator groupValidator;

    private final CurrencyRepository currencyRepository;

    @Override
    public GroupResponse createGroup(CreateGroupRequest request) {

        String currentUserId = SecurityUtils.getCurrentUserId();

        log.info(
                "Creating group '{}' by user '{}'",
                request.getContextName(),
                currentUserId
        );

        AppUser creator = userResolverService.getRegisteredUser(currentUserId);

        groupValidator.validateCreateGroupRequest(
                request,
                creator.getMobileNumber()
        );

        Currency currency = currencyRepository.findById(
                request.getCurrencyCode()
        ).orElseThrow(() ->
                new ResourceNotFoundException(
                        "Currency not found."
                )
        );

        FinancialContext context =
                financialContextMapper.toEntity(
                        request,
                        creator,
                        currency
                );

        LocalDateTime now = LocalDateTime.now();

        context.setCreatedAt(now);
        context.setUpdatedAt(now);
        
        financialContextRepository.save(context);

        List<ContextMember> members = new ArrayList<>();

        ContextMember creatorMember =
                contextMemberMapper.toCreatorMember(
                        context,
                        creator
                );

        members.add(creatorMember);

        for (CreateGroupMemberRequest memberRequest : request.getMembers()) {

            AppUser member =
                    userResolverService.resolveUser(
                            memberRequest.getMobileNumber()
                    );

            String aliasName = memberRequest.getAliasName();

            if (aliasName != null) {
                aliasName = aliasName.trim();
            }

            ContextMember contextMember =
                    contextMemberMapper.toMember(
                            context,
                            member,
                            creator,
                            aliasName
                    );

            members.add(contextMember);
        }

        contextMemberRepository.saveAll(members);

        log.info(
                "Group '{}' created successfully.",
                context.getContextId()
        );

        return financialContextMapper.toResponse(context);
    }

}