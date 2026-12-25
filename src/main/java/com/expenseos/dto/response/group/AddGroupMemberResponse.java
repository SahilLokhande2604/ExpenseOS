package com.expenseos.dto.response.group;

import com.expenseos.enums.ContextMemberRole;
import com.expenseos.enums.MembershipStatus;
import com.expenseos.enums.RegistrationStatus;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class AddGroupMemberResponse {

    private String userId;

    private String displayName;

    private String aliasName;

    private RegistrationStatus registrationStatus;

    private ContextMemberRole role;

    private MembershipStatus membershipStatus;

}
