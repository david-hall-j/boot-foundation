package com.cengage.mts.boot.exception;

import org.springframework.http.HttpStatus;

public class BadGatewayException extends SchoolWebException {

    public BadGatewayException() {
        super(HttpStatus.BAD_GATEWAY);
    }

    public BadGatewayException(String message) {
        super(message, HttpStatus.BAD_GATEWAY);
    }

    public BadGatewayException(String message, Throwable cause) {
        super(message + " - " + cause.getMessage(), cause, HttpStatus.BAD_GATEWAY);
    }

}

