package com.cengage.mts.boot.exception;

import org.springframework.http.HttpStatus;

public class AuthenticationException extends SchoolWebException {

    public AuthenticationException() {
        super(HttpStatus.UNAUTHORIZED);
    }

    public AuthenticationException(String message) {
        super(message, HttpStatus.UNAUTHORIZED);
    }

}
