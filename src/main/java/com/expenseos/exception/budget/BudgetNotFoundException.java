package com.expenseos.exception.budget;

public class BudgetNotFoundException
        extends RuntimeException {

    public BudgetNotFoundException(
            String message
    ) {
        super(message);
    }

}