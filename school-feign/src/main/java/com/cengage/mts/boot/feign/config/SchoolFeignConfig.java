package com.cengage.mts.boot.feign.config;

import com.cengage.mts.boot.feign.SchoolFeign;
import com.cengage.mts.boot.feign.error.SchoolFeignErrorDecoder;
import com.cengage.mts.boot.feign.logs.SchoolFeignNormalizedLogger;
import com.google.gson.Gson;
import feign.Contract;
import feign.Logger;
import feign.codec.Decoder;
import feign.codec.Encoder;
import feign.codec.ErrorDecoder;
import feign.gson.GsonDecoder;
import feign.gson.GsonEncoder;
import feign.spring.SpringContract;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(SchoolFeignProps.class)
public class SchoolFeignConfig {

    @Bean
    public SchoolFeign schoolFeign(
            @Qualifier("schoolFeignLogger") Logger schoolFeignLogger,
            @Qualifier("schoolFeignEncoder") Encoder schoolFeignEncoder,
            @Qualifier("schoolFeignDecoder") Decoder schoolFeignDecoder,
            @Qualifier("schoolFeignErrorDecoder") ErrorDecoder schoolFeignErrorDecoder) {
        return new SchoolFeign(schoolFeignLogger, schoolFeignEncoder, schoolFeignDecoder, schoolFeignErrorDecoder);
    }

    @Bean
    public Logger schoolFeignLogger() {
        return new SchoolFeignNormalizedLogger();
    }

    @Bean
    public Encoder schoolFeignEncoder(Gson gson) {
        return new GsonEncoder(gson);
    }

    @Bean
    public Decoder schoolFeignDecoder(Gson gson) {
        return new GsonDecoder(gson);
    }

    @Bean
    public ErrorDecoder schoolFeignErrorDecoder() {
        return new SchoolFeignErrorDecoder();
    }

    @Bean
    public Contract springContract() {
        return new SpringContract();
    }


}
