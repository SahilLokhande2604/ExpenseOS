package com.expenseos.dto.response.settlement;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SettlementResponse {

    private String settlementId;

    private String contextId;

    private String paidByUserId;

    private String paidByDisplayName;

    private String paidToUserId;

    private String paidToDisplayName;

    private BigDecimal amount;

    private LocalDateTime settlementDate;

    private String createdByUserId;

    private String createdByDisplayName;

    private LocalDateTime createdAt;
}