package com.expenseos.dto.response.group;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GroupResponse {

    private String contextId;

    private String contextName;

    private String description;

    private String currencyCode;

    private String createdBy;
}