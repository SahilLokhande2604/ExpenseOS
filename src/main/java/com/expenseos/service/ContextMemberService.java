package com.expenseos.service;

import com.expenseos.entity.AppUser;
import com.expenseos.entity.ContextMember;

import java.util.List;
import java.util.Map;
import java.util.Set;

public interface ContextMemberService {

    List<ContextMember> getActiveMembers(String contextId);

    Set<String> getActiveMemberIds(String contextId);

    Map<String, ContextMember> getActiveMemberMap(String contextId);

    Map<String, AppUser> getActiveUsers(String contextId);

    boolean isActiveMember(String contextId,
                           String userId);

    Map<String, ContextMember> getActiveContextMembers(
            String contextId
    );

    Map<String, String> getAliasNames(
            String contextId
    );

}