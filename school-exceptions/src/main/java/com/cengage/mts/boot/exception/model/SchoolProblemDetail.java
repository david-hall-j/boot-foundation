package com.cengage.mts.boot.exception.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.ProblemDetail;

import java.util.List;

/**
 * https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-ann-rest-exceptions.html
 */
@Getter
@Setter
public class SchoolProblemDetail extends ProblemDetail {

    private String traceId;
    private String exceptionType;
    private String httpReasonPhrase;
    private List<String> stackTrace;

    public SchoolProblemDetail(ProblemDetail other) {
        super(other);
    }

    public static SchoolProblemDetail from(ProblemDetail problemDetail) {
        return new SchoolProblemDetail(problemDetail);
    }

}
