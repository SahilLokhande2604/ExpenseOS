package com.expenseos.exception.expense;

public class InvalidExpensePayerException extends RuntimeException {

    public InvalidExpensePayerException() {
        super("The selected payer is not a member of this context.");
    }

    public InvalidExpensePayerException(String message) {
        super(message);
    }

}