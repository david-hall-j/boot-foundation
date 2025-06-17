package com.cengage.mts.boot.exception;

import org.springframework.http.HttpStatus;

public class NotAuthorizedException extends SchoolException {

    public NotAuthorizedException() {
        super("Not authorized", HttpStatus.UNAUTHORIZED);
    }

    public NotAuthorizedException(String message) {
        super(message, HttpStatus.UNAUTHORIZED);
    }

}
