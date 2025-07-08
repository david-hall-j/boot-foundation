package com.cengage.mts.boot.logging.spi;

import com.cengage.iam.spring.boot.logging.mdc.provider.ResponseMdcValueProvider;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class SchoolResponseMdcValueProvider implements ResponseMdcValueProvider {

    @Override
    public void accept(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) {
        //no op
    }


}
