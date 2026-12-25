package com.expenseos.dto.request.group;

import com.expenseos.enums.ContextType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CreateGroupRequest {

    @NotBlank(message = "Context name is required")
    private String contextName;

    private String description;

    @NotBlank(message = "Currency is required")
    private String currencyCode;
    
    @NotEmpty(message = "At least one member is required")
    private List<CreateGroupMemberRequest> members;

}
