package com.cengage.mts.boot.exception;

import org.springframework.http.HttpStatus;

public class BadRequestException extends SchoolException {

    public BadRequestException() {
        super("Bad request", HttpStatus.BAD_REQUEST);
    }

    public BadRequestException(String message) {
        super(message, HttpStatus.BAD_REQUEST);
    }

}
