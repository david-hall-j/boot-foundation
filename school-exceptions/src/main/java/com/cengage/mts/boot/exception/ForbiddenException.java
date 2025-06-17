package com.cengage.mts.boot.exception;

import org.springframework.http.HttpStatus;

public class ForbiddenException extends SchoolException {

    public ForbiddenException() {
        super("Forbidden", HttpStatus.FORBIDDEN);
    }

    public ForbiddenException(String message) {
        super(message, HttpStatus.FORBIDDEN);
    }
}
