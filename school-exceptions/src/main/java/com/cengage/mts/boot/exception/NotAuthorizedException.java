package com.cengage.mts.boot.exception;

import org.springframework.http.HttpStatus;

public class NotAuthorizedException extends SchoolWebException {

    public NotAuthorizedException() {
        super(HttpStatus.UNAUTHORIZED);
    }

    public NotAuthorizedException(String message) {
        super(message, HttpStatus.UNAUTHORIZED);
    }

}
