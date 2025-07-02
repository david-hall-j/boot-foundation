package com.cengage.mts.boot.exception;

import org.springframework.http.HttpStatus;

public class NotFoundException extends SchoolWebException {

    public NotFoundException() {
        super(HttpStatus.NOT_FOUND);
    }

    public NotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }

}
