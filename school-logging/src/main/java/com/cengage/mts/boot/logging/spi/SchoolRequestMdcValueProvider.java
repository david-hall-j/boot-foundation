package com.cengage.mts.boot.logging.spi;

import com.cengage.iam.spring.boot.logging.mdc.provider.RequestMdcValueProvider;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.MDC;

public class SchoolRequestMdcValueProvider implements RequestMdcValueProvider {

    public static final String REQUEST_METHOD = "request.method";

    @Override
    public void accept(HttpServletRequest httpServletRequest) {
        MDC.put(REQUEST_METHOD, httpServletRequest.getMethod());
    }
}
