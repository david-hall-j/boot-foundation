package com.cengage.mts.boot.feign.error;

import com.cengage.mts.boot.exception.BadGatewayException;
import feign.Response;
import feign.codec.ErrorDecoder;

/**
 * Wraps the default Exception thrown by Feign's error decoder in a
 * School-specific BadGatewayException (502)
 *
 * This allows the application to handle the error in a consistent way
 *
 * Note: this feature introduces a dependency on the school-exceptions module.
 * We may consider removing this tight coupling in the future
 *
 */
public class SchoolFeignErrorDecoder implements ErrorDecoder {

    private static final ErrorDecoder DEFAULT_ERROR_DECODER = new Default();

    @Override
    public Exception decode(String methodKey, Response response) {
        final Exception defaultException = DEFAULT_ERROR_DECODER.decode(methodKey, response);

        final String errorMessage = "Error processing upstream request: " + defaultException.getMessage();

        return new BadGatewayException(errorMessage, defaultException);

    }
}
