package com.cengage.mts.boot.exception;

import org.springframework.http.HttpStatus;

public class InternalErrorException extends SchoolException {

    public InternalErrorException() {
        super("Internal error", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public InternalErrorException(String message) {
        super(message, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
