package com.expenseos.mapper;

import com.expenseos.dto.request.group.CreateGroupRequest;
import com.expenseos.dto.response.group.GroupResponse;
import com.expenseos.entity.AppUser;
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

        FinancialContext context = new FinancialContext();

        context.setContextId(UUID.randomUUID().toString());

        context.setContextName(request.getContextName().trim());

        context.setDescription(request.getDescription());

        context.setContextType(ContextType.GROUP);

        context.setCurrency(currency);

        context.setCreatedBy(creator);

        context.setContextStatus(ContextStatus.ACTIVE);

        return context;
    }

    public GroupResponse toResponse(
            FinancialContext context
    ) {

        GroupResponse response = new GroupResponse();

        response.setContextId(context.getContextId());

        response.setContextName(context.getContextName());

        response.setDescription(context.getDescription());

        response.setCurrencyCode(
                context.getCurrency().getCurrencyCode()
        );

        response.setCreatedBy(
                context.getCreatedBy().getUserId()
        );

        return response;
    }

}