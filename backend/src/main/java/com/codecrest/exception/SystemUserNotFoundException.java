package com.codecrest.exception;

public class SystemUserNotFoundException extends RuntimeException {
    public SystemUserNotFoundException(String message) {
        super(message);
    }
}
