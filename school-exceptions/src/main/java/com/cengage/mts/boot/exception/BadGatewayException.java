package com.cengage.mts.boot.exception;

import org.springframework.http.HttpStatus;

public class BadGatewayException extends SchoolException {

    public BadGatewayException() {
        super("Bad gateway", HttpStatus.BAD_GATEWAY);
    }

    public BadGatewayException(String message) {
        super(message, HttpStatus.BAD_GATEWAY);
    }

    public BadGatewayException(Throwable cause) {
        super("BAD GATEWAY - Error processing upstream request. " + cause.getMessage(), cause, HttpStatus.BAD_GATEWAY);
    }

}

