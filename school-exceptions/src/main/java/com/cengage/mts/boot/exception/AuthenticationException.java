package com.cengage.mts.boot.exception;

import org.springframework.http.HttpStatus;

public class AuthenticationException extends SchoolException {

    public AuthenticationException() {
        super("Authentication failed", HttpStatus.UNAUTHORIZED);
    }

    public AuthenticationException(String message) {
        super(message, HttpStatus.UNAUTHORIZED);
    }

}
