package com.cengage.mts.boot.feign;

import feign.RequestInterceptor;
import org.springframework.cloud.openfeign.FeignBuilderCustomizer;
import org.springframework.cloud.openfeign.FeignClientBuilder;
import org.springframework.cloud.openfeign.FeignClientFactoryBean;
import org.springframework.context.ApplicationContext;

public class SchoolFeignBuilder extends FeignClientBuilder {

    private final SchoolFeignOauthRegistry schoolFeignOauthRegistry;

    public SchoolFeignBuilder(ApplicationContext applicationContext, SchoolFeignOauthRegistry schoolFeignOauthRegistry) {
        super(applicationContext);
        this.schoolFeignOauthRegistry = schoolFeignOauthRegistry;
    }

    @Override
    public <T> Builder<T> forType(final Class<T> type, final String name) {
        return super.forType(type, name).customize(applyManagedOauth2(name));
    }

    @Override
    public <T> Builder<T> forType(Class<T> type, FeignClientFactoryBean clientFactoryBean, String name) {
        return super.forType(type, clientFactoryBean, name).customize(applyManagedOauth2(name));
    }

    private FeignBuilderCustomizer applyManagedOauth2(String name) {
        return feignBuilder -> {
            final RequestInterceptor requestInterceptor = schoolFeignOauthRegistry.getManagedRequestInterceptor(name);
            if (requestInterceptor != null) {
                feignBuilder.requestInterceptor(requestInterceptor);
            }
        };
    }


}
