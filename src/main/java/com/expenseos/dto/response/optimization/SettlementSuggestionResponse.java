package com.expenseos.dto.response.optimization;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class SettlementSuggestionResponse {

    private String fromUserId;
    private String fromDisplayName;

    private String toUserId;
    private String toDisplayName;

    private BigDecimal amount;
}