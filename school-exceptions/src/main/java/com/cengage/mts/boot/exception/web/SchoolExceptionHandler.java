package com.cengage.mts.boot.exception.web;

import com.cengage.mts.boot.exception.SchoolException;
import com.cengage.mts.boot.exception.model.SchoolErrorResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.Optional;
import java.util.function.Supplier;

/***
 * This service exception handler class handles all the exceptions thrown by {@link org.springframework.web.servlet.DispatcherServlet},
 * means once requests are passed to Spring's servlet from java web layer, spring can throw exceptions,
 * those caught here and converted to proper json responses.
 *
 * Other class, {@link SchoolException} does handle exception at security layer, means before request reaches to Spring's dispatch servlet,
 * java web layer does handle security and those exceptions are handled in {@link SchoolException}
 *
 * It is up to the consumer to wire this bean
 *
 * */
@Slf4j
@RequiredArgsConstructor
public abstract class SchoolExceptionHandler extends ResponseEntityExceptionHandler {

    private final Supplier<String> traceIdSupplier;

    private static final String ERROR_MESSAGE = "Exception occurred while processing request";

    @ExceptionHandler(SchoolException.class)
    public ResponseEntity<SchoolErrorResponse> handleCalderaException(SchoolException exception, WebRequest request) {

        log.error(exception.getMessage(), exception);

        final SchoolErrorResponse schoolErrorResponse = SchoolErrorResponse.builder()
                .status(exception.getStatus().value())
                .developerMessage(exception.getMessage())
                .traceId(traceIdSupplier.get())
                .build();

        return ResponseEntity
                .status(exception.getStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(schoolErrorResponse);
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleGlobalException(Exception exception, WebRequest request) {

        log.error(ERROR_MESSAGE, exception);

        SchoolErrorResponse schoolErrorResponse = SchoolErrorResponse.builder()
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .developerMessage(exception.getMessage())
                .traceId(traceIdSupplier.get())
                .build();

        ResponseEntity<Object> responseEntity = Optional.ofNullable(
                super.handleExceptionInternal(exception, schoolErrorResponse, null, HttpStatus.INTERNAL_SERVER_ERROR, request))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(schoolErrorResponse));

        return ResponseEntity
                .status(responseEntity.getStatusCode())
                .contentType(MediaType.APPLICATION_JSON)
                .body(schoolErrorResponse);
    }

}
