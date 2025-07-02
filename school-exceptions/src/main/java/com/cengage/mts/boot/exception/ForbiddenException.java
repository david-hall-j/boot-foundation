package com.cengage.mts.boot.exception;

import org.springframework.http.HttpStatus;

public class ForbiddenException extends SchoolWebException {

    public ForbiddenException() {
        super(HttpStatus.FORBIDDEN);
    }

    public ForbiddenException(String message) {
        super(message, HttpStatus.FORBIDDEN);
    }
}
