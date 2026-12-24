package com.expenseos.dto.response.auth;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class LoginUserResponse {

    private String userId;

    private String displayName;

    private String mobileNumber;

    private String email;

}
