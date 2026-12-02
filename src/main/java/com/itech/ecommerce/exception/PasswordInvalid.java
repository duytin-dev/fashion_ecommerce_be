package com.itech.ecommerce.exception;

public class PasswordInvalid extends RuntimeException {
    public PasswordInvalid(String message) {
        super(message);
    }
}
