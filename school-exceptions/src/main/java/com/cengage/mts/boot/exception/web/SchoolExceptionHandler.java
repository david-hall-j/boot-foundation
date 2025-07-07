package com.cengage.mts.boot.exception.web;

import com.cengage.mts.boot.exception.SchoolWebException;
import com.cengage.mts.boot.exception.config.SchoolExceptionProps;
import com.cengage.mts.boot.exception.model.SchoolProblemDetail;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.Nullable;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Stream;

@Slf4j
@RequiredArgsConstructor
@RestControllerAdvice
public class SchoolExceptionHandler extends ResponseEntityExceptionHandler {

    private final Supplier<String> traceIdSupplier;
    private final SchoolExceptionProps schoolExceptionProps;

    private static final String ERROR_MESSAGE = "Exception occurred while processing request";
    private static final HttpStatus DEFAULT_STATUS = HttpStatus.INTERNAL_SERVER_ERROR;
    private static final Supplier<HttpHeaders> DEFAULT_HEADERS_SUPPLIER = HttpHeaders::new;
    private static final Supplier<String> NOOP_TRACE_ID_SUPPLIER = () -> null;

    public SchoolExceptionHandler() {
        this(NOOP_TRACE_ID_SUPPLIER);
    }

    public SchoolExceptionHandler(Supplier<String> traceIdSupplier) {
        this(traceIdSupplier, new SchoolExceptionProps());
    }

    @ExceptionHandler(SchoolWebException.class)
    @Nullable
    public ResponseEntity<Object> handleSchoolWebException(SchoolWebException schoolWebException, WebRequest webRequest) {
        SchoolProblemDetail schoolProblemDetail = createSchoolProblemDetail(schoolWebException, schoolWebException.getStatus(), schoolWebException.getMessage(), webRequest);
        return handleExceptionInternal(schoolWebException, schoolProblemDetail, createHttpHeaders(schoolWebException), schoolWebException.getStatus(), webRequest);
    }

    @ExceptionHandler(Exception.class)
    @Nullable
    public ResponseEntity<Object> handleGlobalException(Exception exception, WebRequest webRequest) {
        SchoolProblemDetail schoolProblemDetail = createSchoolProblemDetail(exception, DEFAULT_STATUS, exception.getMessage(), webRequest);
        return handleExceptionInternal(exception, schoolProblemDetail, createHttpHeaders(exception), DEFAULT_STATUS, webRequest);
    }

    /**
     * Adds School Boot logging
     */
    @Override
    @Nullable
    protected ResponseEntity<Object> handleExceptionInternal(Exception exception, Object body, HttpHeaders headers, HttpStatusCode statusCode, WebRequest request) {
        log.error(buildErrorLogMessage(exception), exception);
        return super.handleExceptionInternal(exception, body, headers, statusCode, request);
    }


    protected SchoolProblemDetail createSchoolProblemDetail(Exception exception, HttpStatus status, String defaultDetail, WebRequest webRequest) {
        return this.createSchoolProblemDetail(exception, status, defaultDetail, null, null, webRequest);
    }

    /**
     * This library only intends to coerce the ProblemDetail into a SchoolProblemDetail
     * for exceptions handled here in this class - all others should be handled using
     * the default implementation from the super class.
     *
     * This is the extension point for adding School Boot specific information to the
     * ProblemDetail
     *
     */
    protected SchoolProblemDetail createSchoolProblemDetail(Exception exception, HttpStatus status, String defaultDetail, String detailMessageCode, Object[] detailMessageArguments, WebRequest webRequest) {
        ProblemDetail frameworkProblemDetail = super.createProblemDetail(exception, status, defaultDetail, detailMessageCode, detailMessageArguments, webRequest);
        SchoolProblemDetail schoolProblemDetail = SchoolProblemDetail.from(frameworkProblemDetail);

        schoolProblemDetail.setTraceId(traceIdSupplier.get());
        schoolProblemDetail.setExceptionType(exception.getClass().getName());
        schoolProblemDetail.setHttpReasonPhrase(status.getReasonPhrase());

        if (schoolProblemDetail.getDetail() == null) {
            schoolProblemDetail.setDetail(ERROR_MESSAGE);
        }

        if (schoolExceptionProps.getHandler().isIncludeStackTrace()) {
            final List<String> stackTrace = extractStack(exception);
            schoolProblemDetail.setStackTrace(stackTrace);
        }

        return schoolProblemDetail;
    }


    protected static String buildErrorLogMessage(Exception exception) {
        StringBuilder sb = new StringBuilder();
        sb.append(ERROR_MESSAGE);
        if (exception.getMessage() != null) {
            sb.append(": ").append(exception.getMessage());
        }
        return sb.toString();
    }

    /**
     * Possible extension point for adding custom headers to the response
     */
    protected HttpHeaders createHttpHeaders(Exception ex) {
        return DEFAULT_HEADERS_SUPPLIER.get();
    }

    private List<String> extractStack(Throwable error) {
        final StackTraceElement[] stackTrace = error.getStackTrace();
        return Stream.of(stackTrace)
                .map(StackTraceElement::toString)
                .toList();
    }

}
