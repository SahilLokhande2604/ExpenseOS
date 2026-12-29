package com.expenseos.controller;

import com.expenseos.dto.request.group.CreateGroupMemberRequest;
import com.expenseos.dto.request.group.CreateGroupRequest;
import com.expenseos.dto.response.ApiResponse;
import com.expenseos.dto.response.group.GroupDetailResponse;
import com.expenseos.dto.response.group.GroupMemberResponse;
import com.expenseos.dto.response.group.GroupResponse;
import com.expenseos.dto.response.group.GroupSummaryResponse;
import com.expenseos.service.GroupService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/groups")
@RequiredArgsConstructor
public class GroupController {

    private final GroupService groupService;

    @PostMapping
    public ResponseEntity<ApiResponse<GroupResponse>> createGroup(
            @Valid @RequestBody CreateGroupRequest request
    ) {

        GroupResponse response =
                groupService.createGroup(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        ApiResponse.<GroupResponse>builder()
                                .success(true)
                                .message("Group created successfully.")
                                .data(response)
                                .build()
                );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<GroupSummaryResponse>>> getMyGroups() {

        List<GroupSummaryResponse> groups = groupService.getMyGroups();

        return ResponseEntity.ok(
                ApiResponse.<List<GroupSummaryResponse>>builder()
                        .success(true)
                        .message("Groups fetched successfully.")
                        .data(groups)
                        .build()
        );
    }

    @GetMapping("/{contextId}")
    public ResponseEntity<ApiResponse<GroupDetailResponse>> getGroup(
            @PathVariable String contextId
    ) {

        GroupDetailResponse response =
                groupService.getGroup(contextId);

        return ResponseEntity.ok(
                ApiResponse.<GroupDetailResponse>builder()
                        .success(true)
                        .message("Group fetched successfully.")
                        .data(response)
                        .build()
        );
    }

    @GetMapping("/{contextId}/members")
    public ResponseEntity<ApiResponse<List<GroupMemberResponse>>> getGroupMembers(
            @PathVariable String contextId
    ) {

        List<GroupMemberResponse> response =
                groupService.getGroupMembers(contextId);

        return ResponseEntity.ok(
                ApiResponse.<List<GroupMemberResponse>>builder()
                        .success(true)
                        .message("Group members fetched successfully.")
                        .data(response)
                        .build()
        );
    }
    @PostMapping("/{contextId}/members")
    public ResponseEntity<ApiResponse<GroupMemberResponse>> addGroupMember(
            @PathVariable String contextId,
            @Valid @RequestBody CreateGroupMemberRequest request
    ) {

        GroupMemberResponse response =
                groupService.addGroupMember(
                        contextId,
                        request
                );

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        ApiResponse.<GroupMemberResponse>builder()
                                .success(true)
                                .message("Member added successfully.")
                                .data(response)
                                .build()
                );
    }

}