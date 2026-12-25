package com.expenseos.mapper;

import com.expenseos.entity.AppUser;
import com.expenseos.entity.ContextMember;
import com.expenseos.entity.ContextMemberId;
import com.expenseos.entity.FinancialContext;
import com.expenseos.enums.ContextMemberRole;
import com.expenseos.enums.MembershipStatus;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class ContextMemberMapper {

    public ContextMember toCreatorMember(
            FinancialContext context,
            AppUser creator
    ) {

        ContextMember member = new ContextMember();

        ContextMemberId id = new ContextMemberId();
        id.setContextId(context.getContextId());
        id.setUserId(creator.getUserId());

        member.setId(id);

        member.setContext(context);
        member.setUser(creator);

        member.setAliasName(creator.getDisplayName());

        member.setRole(ContextMemberRole.ADMIN);
        member.setMembershipStatus(MembershipStatus.ACTIVE);

        member.setAddedBy(creator);

        member.setJoinedAt(LocalDateTime.now());

        return member;
    }

    public ContextMember toMember(
            FinancialContext context,
            AppUser member,
            AppUser addedBy,
            String aliasName
    ) {

        ContextMember contextMember = new ContextMember();

        ContextMemberId id = new ContextMemberId();
        id.setContextId(context.getContextId());
        id.setUserId(member.getUserId());

        contextMember.setId(id);

        contextMember.setContext(context);
        contextMember.setUser(member);

        contextMember.setAliasName(aliasName);

        contextMember.setRole(ContextMemberRole.MEMBER);
        contextMember.setMembershipStatus(MembershipStatus.ACTIVE);

        contextMember.setAddedBy(addedBy);

        contextMember.setJoinedAt(LocalDateTime.now());

        return contextMember;
    }

}