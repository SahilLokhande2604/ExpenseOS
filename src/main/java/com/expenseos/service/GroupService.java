package com.expenseos.service;

import com.expenseos.dto.request.group.CreateGroupRequest;
import com.expenseos.dto.response.group.GroupResponse;

public interface GroupService {

    GroupResponse createGroup(CreateGroupRequest request);

}