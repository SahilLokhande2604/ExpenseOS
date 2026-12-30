package com.expenseos.exception.expense;

public class DuplicateExpenseParticipantException extends RuntimeException {

    public DuplicateExpenseParticipantException() {
        super("Duplicate participants are not allowed in an expense.");
    }

    public DuplicateExpenseParticipantException(String message) {
        super(message);
    }

}