package com.cengage.mts.boot.exception.model;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public final class SchoolErrorResponse {

    private int status;
    private String developerMessage;
    private String frameworkMessage;
    private String traceId;

}
