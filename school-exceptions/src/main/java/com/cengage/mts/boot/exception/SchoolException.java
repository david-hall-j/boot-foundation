package com.cengage.mts.boot.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class SchoolException extends RuntimeException {

    private final HttpStatus status;

    public SchoolException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }

    public SchoolException(String message, Throwable cause, HttpStatus status) {
        super(message, cause);
        this.status = status;
    }

}
