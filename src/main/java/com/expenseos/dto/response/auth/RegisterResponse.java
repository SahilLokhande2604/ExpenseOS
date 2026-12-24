package com.expenseos.dto.response.auth;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class RegisterResponse {

    private String userId;

    private String displayName;

    private String mobileNumber;

    private String email;

    private String registrationStatus;

    private String accountStatus;

}