package com.cengage.mts.boot.exception;

import org.springframework.http.HttpStatus;

public class NotFoundException extends SchoolException {

    public NotFoundException() {
        super("Not found", HttpStatus.NOT_FOUND);
    }

    public NotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }

}
