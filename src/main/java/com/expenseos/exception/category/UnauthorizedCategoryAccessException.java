package com.expenseos.exception.category;

public class UnauthorizedCategoryAccessException extends RuntimeException {

    public UnauthorizedCategoryAccessException(String message) {
        super(message);
    }

}