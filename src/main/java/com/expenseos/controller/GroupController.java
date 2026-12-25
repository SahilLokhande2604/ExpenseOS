package com.expenseos.controller;

import com.expenseos.dto.request.group.CreateGroupRequest;
import com.expenseos.dto.response.ApiResponse;
import com.expenseos.dto.response.group.GroupResponse;
import com.expenseos.service.GroupService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
                        new ApiResponse<>(
                                true,
                                "Group created successfully.",
                                response
                        )
                );
    }

}