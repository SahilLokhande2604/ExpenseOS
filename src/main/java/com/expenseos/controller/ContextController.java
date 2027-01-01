package com.expenseos.controller;

import com.expenseos.dto.response.ApiResponse;
import com.expenseos.dto.response.context.PersonalContextResponse;
import com.expenseos.service.ContextService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/context")
public class ContextController {

    private final ContextService contextService;

    @GetMapping("/personal")
    public ApiResponse<PersonalContextResponse> getPersonalContext() {

        return ApiResponse.<PersonalContextResponse>builder()
                .success(true)
                .message("Personal context fetched successfully.")
                .data(contextService.getPersonalContext())
                .build();
    }
}