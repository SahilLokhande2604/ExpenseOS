package com.expenseos.validation.validator;

import com.expenseos.dto.request.group.CreateGroupMemberRequest;
import com.expenseos.dto.request.group.CreateGroupRequest;
import com.expenseos.exception.BadRequestException;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class GroupValidator {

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

    private void validateDuplicateMembers(
            CreateGroupRequest request
    ) {

        Set<String> mobiles = new HashSet<>();

        for (CreateGroupMemberRequest member
                : request.getMembers()) {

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

        for (CreateGroupMemberRequest member
                : request.getMembers()) {

            if (creatorMobile.equals(member.getMobileNumber())) {

                throw new BadRequestException(
                        "Creator should not be added manually."
                );
            }
        }
    }

}