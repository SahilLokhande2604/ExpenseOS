package com.expenseos.dto.response.group;

import com.expenseos.enums.ContextStatus;
import com.expenseos.enums.ContextType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GroupDetailResponse {

    private String contextId;

    private String contextName;

    private String description;

    private String currencyCode;

    private ContextType contextType;

    private ContextStatus contextStatus;

    private String createdBy;

    private LocalDateTime createdAt;

    private Long memberCount;

}