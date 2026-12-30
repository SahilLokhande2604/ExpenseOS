package com.expenseos.exception.expense;

public class InvalidExpenseShareException extends RuntimeException {

    public InvalidExpenseShareException() {
        super("Total share amount must be equal to the total expense amount.");
    }

    public InvalidExpenseShareException(String message) {
        super(message);
    }

}