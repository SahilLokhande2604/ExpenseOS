package com.expenseos.service.impl;

import com.expenseos.entity.AppUser;
import com.expenseos.entity.ContextMember;
import com.expenseos.enums.MembershipStatus;
import com.expenseos.repository.ContextMemberRepository;
import com.expenseos.service.ContextMemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ContextMemberServiceImpl
        implements ContextMemberService {

    private final ContextMemberRepository contextMemberRepository;

    @Override
    public List<ContextMember> getActiveMembers(String contextId) {

        return contextMemberRepository
                .findByContext_ContextIdAndMembershipStatus(
                        contextId,
                        MembershipStatus.ACTIVE
                );
    }

    @Override
    public Set<String> getActiveMemberIds(String contextId) {

        return getActiveMembers(contextId)
                .stream()
                .map(ContextMember::getUser)
                .map(AppUser::getUserId)
                .collect(Collectors.toSet());
    }

    @Override
    public Map<String, ContextMember> getActiveMemberMap(String contextId) {

        return getActiveMembers(contextId)
                .stream()
                .collect(Collectors.toMap(
                        member -> member.getUser().getUserId(),
                        member -> member
                ));
    }

    @Override
    public Map<String, AppUser> getActiveUsers(String contextId) {

        return getActiveMembers(contextId)
                .stream()
                .collect(Collectors.toMap(
                        member -> member.getUser().getUserId(),
                        ContextMember::getUser
                ));
    }

    @Override
    public boolean isActiveMember(String contextId,
                                  String userId) {

        return getActiveMemberIds(contextId)
                .contains(userId);
    }

    @Override
    public Map<String, ContextMember> getActiveContextMembers(
            String contextId) {

        return contextMemberRepository
                .findByContext_ContextIdAndMembershipStatus(
                        contextId,
                        MembershipStatus.ACTIVE
                )
                .stream()
                .collect(Collectors.toMap(
                        member -> member.getUser().getUserId(),
                        Function.identity()
                ));
    }

    @Override
    public Map<String, String> getAliasNames(
            String contextId) {

        return contextMemberRepository
                .findByContext_ContextIdAndMembershipStatus(
                        contextId,
                        MembershipStatus.ACTIVE
                )
                .stream()
                .collect(Collectors.toMap(
                        member -> member.getUser().getUserId(),
                        ContextMember::getAliasName
                ));
    }

}