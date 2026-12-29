package com.expenseos.validation.validator;

import com.expenseos.dto.request.group.CreateGroupMemberRequest;
import com.expenseos.dto.request.group.CreateGroupRequest;
import com.expenseos.entity.ContextMember;
import com.expenseos.entity.FinancialContext;
import com.expenseos.enums.ContextMemberRole;
import com.expenseos.enums.MembershipStatus;
import com.expenseos.exception.BadRequestException;
import com.expenseos.exception.custom.GroupNotFoundException;
import com.expenseos.exception.custom.MemberAlreadyExistsException;
import com.expenseos.repository.ContextMemberRepository;
import com.expenseos.repository.FinancialContextRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class GroupValidator {

    private final FinancialContextRepository financialContextRepository;

    private final ContextMemberRepository contextMemberRepository;

    public void validateCreateGroupRequest(
            CreateGroupRequest request,
            String creatorMobileNumber
    ) {

        validateDuplicateMembers(request);

        validateCreatorNotAddedTwice(
                request,
                creatorMobileNumber
        );
    }

    public FinancialContext validateGroupExists(
            String contextId
    ) {

        return financialContextRepository
                .findByContextId(contextId)
                .orElseThrow(() ->
                        new GroupNotFoundException(
                                "Group not found."
                        )
                );
    }

    public void validateActiveMembership(
            String contextId,
            String userId
    ) {

        boolean exists =
                contextMemberRepository
                        .existsByContext_ContextIdAndUser_UserIdAndMembershipStatus(
                                contextId,
                                userId,
                                MembershipStatus.ACTIVE
                        );

        if (!exists) {
            throw new AccessDeniedException(
                    "You are not an active member of this group."
            );
        }
    }

    private void validateDuplicateMembers(
            CreateGroupRequest request
    ) {

        Set<String> mobiles = new HashSet<>();

        for (CreateGroupMemberRequest member : request.getMembers()) {

            if (!mobiles.add(member.getMobileNumber())) {

                throw new BadRequestException(
                        "Duplicate mobile number : "
                                + member.getMobileNumber()
                );
            }
        }
    }

    private void validateCreatorNotAddedTwice(
            CreateGroupRequest request,
            String creatorMobile
    ) {

        for (CreateGroupMemberRequest member : request.getMembers()) {

            if (creatorMobile.equals(member.getMobileNumber())) {

                throw new BadRequestException(
                        "Creator should not be added manually."
                );
            }
        }
    }

    public void validateAdminAccess(
            String contextId,
            String userId
    ) {

        ContextMember member =
                contextMemberRepository
                        .findByContext_ContextIdAndUser_UserId(
                                contextId,
                                userId
                        )
                        .orElseThrow(() ->
                                new AccessDeniedException(
                                        "You are not a member of this group."
                                )
                        );

        if (member.getRole() != ContextMemberRole.ADMIN) {
            throw new AccessDeniedException(
                    "Only group admin can perform this operation."
            );
        }
    }

    public void validateUserNotAlreadyMember(
            String contextId,
            String userId
    ) {

        boolean exists =
                contextMemberRepository
                        .existsByContext_ContextIdAndUser_UserId(
                                contextId,
                                userId
                        );

        if (exists) {
            throw new MemberAlreadyExistsException(
                    "User is already a member of this group."
            );
        }
    }

}