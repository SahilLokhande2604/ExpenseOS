package com.expenseos.mapper;

import com.expenseos.dto.request.group.CreateGroupRequest;
import com.expenseos.dto.response.group.GroupDetailResponse;
import com.expenseos.dto.response.group.GroupMemberResponse;
import com.expenseos.dto.response.group.GroupResponse;
import com.expenseos.dto.response.group.GroupSummaryResponse;
import com.expenseos.entity.AppUser;
import com.expenseos.entity.ContextMember;
import com.expenseos.entity.Currency;
import com.expenseos.entity.FinancialContext;
import com.expenseos.enums.ContextStatus;
import com.expenseos.enums.ContextType;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class FinancialContextMapper {

    public FinancialContext toEntity(
            CreateGroupRequest request,
            AppUser creator,
            Currency currency
    ) {

        return FinancialContext.builder()
                .contextId(UUID.randomUUID().toString())
                .contextName(request.getContextName().trim())
                .description(request.getDescription())
                .contextType(ContextType.GROUP)
                .currency(currency)
                .createdBy(creator)
                .contextStatus(ContextStatus.ACTIVE)
                .build();
    }

    public GroupResponse toResponse(
            FinancialContext context
    ) {

        return GroupResponse.builder()
                .contextId(context.getContextId())
                .contextName(context.getContextName())
                .description(context.getDescription())
                .currencyCode(context.getCurrency().getCurrencyCode())
                .createdBy(context.getCreatedBy().getUserId())
                .build();
    }

    public GroupSummaryResponse toGroupSummaryResponse(
            FinancialContext context
    ) {

        return GroupSummaryResponse.builder()
                .contextId(context.getContextId())
                .contextName(context.getContextName())
                .description(context.getDescription())
                .currencyCode(context.getCurrency().getCurrencyCode())
                .contextType(context.getContextType())
                .contextStatus(context.getContextStatus())
                .build();
    }

    public GroupDetailResponse toGroupDetailResponse(
            FinancialContext context,
            Long memberCount
    ){
        return GroupDetailResponse.builder()
                .contextId(context.getContextId())
                .contextName(context.getContextName())
                .description(context.getDescription())
                .currencyCode(context.getCurrency().getCurrencyCode())
                .contextType(context.getContextType())
                .contextStatus(context.getContextStatus())
                .createdBy(context.getCreatedBy().getUserId())
                .createdAt(context.getCreatedAt())
                .memberCount(memberCount)
                .build();
    }

    public GroupMemberResponse toGroupMemberResponse(
            ContextMember member
    ) {

        String displayName = member.getUser().getDisplayName();

        if (displayName == null || displayName.isBlank()) {
            displayName = member.getAliasName();
        }

        return GroupMemberResponse.builder()
                .userId(member.getUser().getUserId())
                .displayName(displayName)
                .aliasName(member.getAliasName())
                .role(member.getRole())
                .membershipStatus(member.getMembershipStatus())
                .registrationStatus(member.getUser().getRegistrationStatus())
                .build();
    }

}