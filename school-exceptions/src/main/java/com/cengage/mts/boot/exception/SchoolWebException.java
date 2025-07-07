package com.cengage.mts.boot.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class SchoolWebException extends RuntimeException {

    private final HttpStatus status;

    public SchoolWebException(HttpStatus status) {
        this(status.getReasonPhrase(), status);
    }

    public SchoolWebException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }

    public SchoolWebException(String message, Throwable cause, HttpStatus status) {
        super(message, cause);
        this.status = status;
    }

    //@Override
    //public ProblemDetail getBody() {
    //    return ProblemDetail.forStatusAndDetail(status, getMessage());
    //}
    //
    //@Override
    //public HttpStatusCode getStatusCode() {
    //    return HttpStatus.BAD_GATEWAY;
    //}

}
