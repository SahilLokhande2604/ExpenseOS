package com.expenseos.dto.response.group;

import com.expenseos.enums.ContextStatus;
import com.expenseos.enums.ContextType;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GroupSummaryResponse {

    private String contextId;

    private String contextName;

    private String description;

    private String currencyCode;

    private ContextType contextType;

    private ContextStatus contextStatus;

}