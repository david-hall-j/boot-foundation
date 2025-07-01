package com.cengage.mts.boot.feign;

import feign.Feign;
import feign.Logger;
import feign.codec.Decoder;
import feign.codec.Encoder;
import feign.codec.ErrorDecoder;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Wrapper for Feign builder to configure logging, exception handling, and other settings.
 */
@Slf4j
@Component
@AllArgsConstructor
public class SchoolFeign {

    private final Logger schoolFeignLogger;
    private final Encoder schoolFeignEncoder;
    private final Decoder schoolFeignDecoder;
    private final ErrorDecoder schoolFeignErrorDecoder;

    public Feign.Builder builder() {
        Feign.Builder builder = Feign.builder();

        builder.logger(schoolFeignLogger);
        builder.logLevel(Logger.Level.FULL);

        builder.encoder(schoolFeignEncoder);
        builder.decoder(schoolFeignDecoder);

        builder.errorDecoder(schoolFeignErrorDecoder);

        return builder;
    }

}
