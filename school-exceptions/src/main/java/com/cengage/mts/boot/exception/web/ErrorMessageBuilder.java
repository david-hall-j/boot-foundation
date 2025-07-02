package com.cengage.mts.boot.exception.web;

import com.cengage.mts.boot.exception.SchoolWebException;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ErrorMessageBuilder {

    public static String buildFrameworkErrorMessage(SchoolWebException schoolWebException) {
        return buildFrameworkErrorMessage(schoolWebException.getStatus());
    }

    public static String buildFrameworkErrorMessage(HttpStatus status) {
        return String.format("[HTTP %s] %s", status.value(), status.getReasonPhrase());
    }

    public static String buildGlobalExceptionMessage(HttpStatus status, Exception exception) {
        final String frameworkMessage = buildFrameworkErrorMessage(status);
        return String.format("%s - %s", frameworkMessage, exception.getClass().getSimpleName());
    }

}
