package com.expenseos.exception.context;

public class ContextAccessDeniedException extends RuntimeException {

    public ContextAccessDeniedException() {
        super("You are not a member of this financial context.");
    }

    public ContextAccessDeniedException(String message) {
        super(message);
    }

}