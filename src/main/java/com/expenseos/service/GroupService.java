package com.expenseos.service;

import com.expenseos.dto.request.group.CreateGroupMemberRequest;
import com.expenseos.dto.request.group.CreateGroupRequest;
import com.expenseos.dto.response.group.GroupDetailResponse;
import com.expenseos.dto.response.group.GroupMemberResponse;
import com.expenseos.dto.response.group.GroupResponse;
import com.expenseos.dto.response.group.GroupSummaryResponse;

import java.util.List;

public interface GroupService {

    GroupResponse createGroup(CreateGroupRequest request);

    List<GroupSummaryResponse> getMyGroups();

    GroupDetailResponse getGroup(String contextId);

    List<GroupMemberResponse> getGroupMembers(
            String contextId
    );

    GroupMemberResponse addGroupMember(
            String contextId,
            CreateGroupMemberRequest request
    );

}