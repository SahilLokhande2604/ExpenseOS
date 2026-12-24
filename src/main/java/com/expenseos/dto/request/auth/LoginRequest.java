package com.expenseos.dto.request.auth;

import com.expenseos.constants.RegexConstants;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequest {

    @NotBlank(message = "Mobile number is required")
    @Pattern(
            regexp = RegexConstants.MOBILE_NUMBER,
            message = "Invalid mobile number"
    )
    private String mobileNumber;

    @NotBlank(message = "Password is required")
    private String password;

}