package com.expenseos.dto.response.group;

import com.expenseos.entity.ContextMember;
import com.expenseos.enums.ContextMemberRole;
import com.expenseos.enums.MembershipStatus;
import com.expenseos.enums.RegistrationStatus;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class GroupMemberResponse {

    private String userId;

    private String displayName;

    private String aliasName;

    private ContextMemberRole role;

    private MembershipStatus membershipStatus;

    private RegistrationStatus registrationStatus;

}