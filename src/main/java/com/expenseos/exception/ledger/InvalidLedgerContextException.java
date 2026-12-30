package com.expenseos.exception.ledger;

public class InvalidLedgerContextException
        extends RuntimeException {

    public InvalidLedgerContextException() {
        super("Ledger entries must belong to the same context.");
    }
}
