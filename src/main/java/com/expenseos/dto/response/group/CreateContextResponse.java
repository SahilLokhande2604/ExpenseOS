package com.expenseos.dto.response.group;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CreateContextResponse {

    private String contextId;

    private String contextName;

    private String message;

}