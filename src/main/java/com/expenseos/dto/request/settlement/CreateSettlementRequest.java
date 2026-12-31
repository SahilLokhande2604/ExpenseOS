package com.expenseos.dto.request.settlement;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class CreateSettlementRequest {

    @NotBlank(message = "Context ID is required.")
    private String contextId;

    @NotBlank(message = "Paid by user ID is required.")
    private String paidByUserId;

    @NotBlank(message = "Paid to user ID is required.")
    private String paidToUserId;

    @NotNull(message = "Amount is required.")
    @DecimalMin(
            value = "0.01",
            message = "Amount must be greater than zero."
    )
    private BigDecimal amount;

    @NotNull(message = "Settlement date is required.")
    private LocalDateTime settlementDate;
}