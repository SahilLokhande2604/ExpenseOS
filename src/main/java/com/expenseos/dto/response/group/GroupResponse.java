package com.expenseos.dto.response.group;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GroupResponse {

    private String contextId;

    private String contextName;

    private String description;

    private String currencyCode;

    private String createdBy;
}