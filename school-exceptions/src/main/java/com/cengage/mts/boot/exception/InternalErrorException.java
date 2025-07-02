package com.cengage.mts.boot.exception;

import org.springframework.http.HttpStatus;

public class InternalErrorException extends SchoolWebException {

    public InternalErrorException() {
        super(HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public InternalErrorException(String message) {
        super(message, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
