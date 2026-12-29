package com.expenseos.mapper;

import com.expenseos.dto.request.auth.RegisterRequest;
import com.expenseos.dto.request.group.CreateGroupMemberRequest;
import com.expenseos.dto.response.auth.RegisterResponse;
import com.expenseos.entity.AppUser;
import com.expenseos.enums.RegistrationStatus;
import com.expenseos.enums.AccountStatus;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class UserMapper {

    public AppUser toEntity(RegisterRequest request, String encodedPassword) {

        LocalDateTime now = LocalDateTime.now();

        return AppUser.builder()
                .userId((UUID.randomUUID()).toString())
                .displayName(request.getDisplayName())
                .mobileNumber(request.getMobileNumber())
                .email(request.getEmail())
                .passwordHash(encodedPassword)
                .registrationStatus(RegistrationStatus.REGISTERED)
                .accountStatus(AccountStatus.ACTIVE)
                .createdAt(now)
                .updatedAt(now)
                .build();
    }

    public RegisterResponse toRegisterResponse(AppUser user) {

        return RegisterResponse.builder()
                .userId(user.getUserId())
                .displayName(user.getDisplayName())
                .mobileNumber(user.getMobileNumber())
                .email(user.getEmail())
                .registrationStatus(user.getRegistrationStatus().name())
                .accountStatus(user.getAccountStatus().name())
                .build();
    }
}