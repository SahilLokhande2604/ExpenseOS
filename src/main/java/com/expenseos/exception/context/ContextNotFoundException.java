package com.expenseos.exception.context;

public class ContextNotFoundException extends RuntimeException {

    public ContextNotFoundException(
            String message
    ) {
        super(message);
    }
}
