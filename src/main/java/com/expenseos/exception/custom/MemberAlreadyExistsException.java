package com.expenseos.exception.custom;

public class MemberAlreadyExistsException
        extends RuntimeException {

    public MemberAlreadyExistsException(
            String message
    ) {
        super(message);
    }

}