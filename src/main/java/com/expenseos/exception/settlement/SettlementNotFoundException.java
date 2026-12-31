package com.expenseos.exception.settlement;

public class SettlementNotFoundException
        extends RuntimeException {

    public SettlementNotFoundException(
            String settlementId) {

        super(
                "Settlement not found with id: "
                        + settlementId
        );
    }
}