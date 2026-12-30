package com.expenseos.exception.expense;

public class ExpenseParticipantNotInContextException extends RuntimeException {

    public ExpenseParticipantNotInContextException() {
        super("One or more participants are not members of this context.");
    }

    public ExpenseParticipantNotInContextException(String message) {
        super(message);
    }

}