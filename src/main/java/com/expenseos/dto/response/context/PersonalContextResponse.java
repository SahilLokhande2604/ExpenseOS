package com.expenseos.dto.response.context;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PersonalContextResponse {

    private String contextId;
    private String contextName;
    private String currencyCode;

}