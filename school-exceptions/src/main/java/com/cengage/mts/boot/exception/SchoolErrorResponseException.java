package com.cengage.mts.boot.exception;

import com.cengage.mts.boot.exception.model.SchoolProblemDetail;
import org.slf4j.MDC;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.lang.Nullable;
import org.springframework.web.ErrorResponseException;

import java.util.Locale;

/**
 * Leaving this class here to show a more 'Spring native' way of handling exceptions.
 *
 * The ErrorResponseException implements the ErrorResponse interface, which allows for a
 * self-encapsulating Exception that can carry both the HTTP status code and the response body.
 *
 * Some notes/observations on this approach:
 *
 * You must encapsulate all data for building the response inside the exception itself.
 * This could be a good thing, or it could be a bad thing, depending on your use case.
 *
 * If all the data needed to construct the response cannot be encapsulated inside the
 * Exception, you will need to implement a custom ExceptionHandler to augment the data,
 * which kind of defeats the purpose of going with the encapsulation approach
 *
 * No constructors on ErrorResponseException easily expose the RuntimeException message,
 * so if you want a consumer to provide a cusotm message, you need to declare another custom
 * string field in your concrete exception class
 *
 */
@Deprecated
public class SchoolErrorResponseException extends ErrorResponseException {

    @Nullable
    private String developerMessage;

    public SchoolErrorResponseException(HttpStatusCode status) {
        super(status);
        HttpStatus httpStatus = HttpStatus.resolve(status.value());
        this.developerMessage = httpStatus.getReasonPhrase();
    }

    public SchoolErrorResponseException(String developerMessage) {
        super(HttpStatus.INTERNAL_SERVER_ERROR);
        this.developerMessage = developerMessage;
    }

    @Override
    public ProblemDetail updateAndGetBody(MessageSource messageSource, Locale locale) {
        ProblemDetail problemDetail = super.updateAndGetBody(messageSource, locale);
        SchoolProblemDetail schoolProblemDetail = SchoolProblemDetail.from(problemDetail);
        schoolProblemDetail.setExceptionType(this.getClass().getSimpleName());
        schoolProblemDetail.setDetail(this.developerMessage);
        schoolProblemDetail.setTraceId(MDC.get("X-B3-TraceId"));
        return schoolProblemDetail;
    }

}
