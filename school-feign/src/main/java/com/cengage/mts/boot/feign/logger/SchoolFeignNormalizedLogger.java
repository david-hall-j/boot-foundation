package com.cengage.mts.boot.feign.logger;

import feign.Logger;
import feign.Request;
import feign.Response;
import feign.Util;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Set;

@Slf4j
public class SchoolFeignNormalizedLogger extends Logger {

    /**
     * Only log the request body for these HTTP methods.
     */
    private final Set<Request.HttpMethod> LOG_REQUEST_BODY_METHODS = Set.of(
            Request.HttpMethod.POST,
            Request.HttpMethod.PUT,
            Request.HttpMethod.PATCH
    );

    @Override
    protected void logRequest(String configKey, Level logLevel, Request request) {

        if (logLevel == Level.NONE) {
            return;
        }
        // Regarding Log Level: Feign will not call these methods at all if the Logger.Level is set to NONE.

        StringBuilder logEntry = new StringBuilder();
        logEntry.append("Feign request (outgoing)");

        // Basic log information
        logEntry
                .append(" | httpMethod: ")
                .append(request.httpMethod().name())
                .append(" | requestUrl: ")
                .append(request.url())
                .append(" | caller: ")
                .append(configKey);

        if (logLevel == Level.HEADERS || logLevel == Level.FULL) {
            logEntry.append(" | feign_request_headers: ");
            logEntry.append(request.headers().toString());
        }

        if (logLevel == Level.FULL) {
            if (LOG_REQUEST_BODY_METHODS.contains(request.httpMethod())) {
                logEntry.append(" | feign_request_body: ");
                logEntry.append(extractRequestBody(request));
            }
        }

        log(logEntry.toString());
    }

    @Override
    protected Response logAndRebufferResponse(String configKey, Level logLevel, Response response, long elapsedTime)
            throws IOException {

        if (logLevel == Level.NONE) {
           return response;
        }

        StringBuilder logEntry = new StringBuilder();
        logEntry.append("Feign response (incoming)");

        // Basic log information
        logEntry
                .append(" | responseStatus: ")
                .append(response.status())
                .append(" | elapsedTime: ")
                .append(elapsedTime).append(" ms")
                .append(" | caller: ")
                .append(configKey);

        // I don't see a ton of value in logging the headers on the response
        // Eventually this could be a configuration option, if we see value in the future
        //if (logLevel == Level.HEADERS || logLevel == Level.FULL) {
        //    logEntry.append(" | feign_response_headers: ");
        //    logEntry.append(response.headers().toString());
        //}

        if (logLevel == Level.FULL) {
            final byte[] responseBodyAsBytes = response.body() != null
                    ? Util.toByteArray(response.body().asInputStream())
                    : new byte[0];
            final String responseBody = new String(responseBodyAsBytes);
            logEntry.append(" | feign_response_body: ");
            logEntry.append(responseBody);

            log(logEntry.toString());

            // need to recreate response otherwise, we will end up with the exception.
            // The reason is response streams are read and always closed before returning
            return response.toBuilder().body(responseBodyAsBytes).build();


        }

        log(logEntry.toString());
        return response;

    }

    protected final void log(String msg) {
        log(msg, "", "");
    }

    @Override
    protected void log(String msg, String var2, Object... args) {
        log.info(msg);
    }

    private String extractRequestBody(Request request) {

        final Charset requestCharset = request.charset();

        if (requestCharset != null) {
            return new String(request.body(), request.charset());
        } else {
            return null;
        }

    }

}
