package com.expenseos.dto.request.auth;

import com.expenseos.constants.RegexConstants;
import com.expenseos.constants.ValidationConstants;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {

    @NotBlank(message = "Display name is required")
    @Size(
            min = ValidationConstants.DISPLAY_NAME_MIN,
            max = ValidationConstants.DISPLAY_NAME_MAX
    )
    private String displayName;

    @NotBlank(message = "Mobile number is required")
    @Pattern(
            regexp = RegexConstants.MOBILE_NUMBER,
            message = "Invalid mobile number"
    )
    private String mobileNumber;

    @Email(message = "Invalid email")
    private String email;

    @NotBlank(message = "Password is required")
    @Pattern(
            regexp = RegexConstants.PASSWORD,
            message = "Password must contain uppercase, lowercase, digit and special character."
    )
    private String password;

}