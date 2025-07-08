package com.cengage.mts.boot.actuator.config;

import com.cengage.mts.boot.actuator.endpoints.GitCommitHashEndpoint;
import com.cengage.mts.boot.actuator.endpoints.VersionEndpoint;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.actuate.autoconfigure.endpoint.condition.ConditionalOnAvailableEndpoint;
import org.springframework.boot.actuate.autoconfigure.endpoint.web.WebEndpointAutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnResource;
import org.springframework.boot.info.BuildProperties;
import org.springframework.boot.info.GitProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Both beans registered here are redundant to the data that can be supported
 * out-of-the-box by the Spring Boot Actuator 'info' endpoint, if configured
 * correctly.
 *
 * See ProjectInfoAutoConfiguration and InfoContributorAutoConfiguration,
 * and InfoEndpointAutoConfiguration from the Spring Boot Actuator source code.
 *
 * Additional custom InfoContributor beans can be registered if needed
 *
 * The @ConditionalOnAvailableEndpoint annotations leverage the existing actuator config
 * framework, so these endpoints can be enabled or disabled using configuration properties
 * as you would for any other actuator endpoints
 */
@Slf4j
@Configuration
// This conditional checks that the consuming context
// has the spring-boot-starter-actuator dependency on the classpath
@ConditionalOnClass(WebEndpointAutoConfiguration.class)
public class SchoolActuatorAutoConfig {

    @Bean
    @ConditionalOnResource(resources = "${spring.info.build.location:classpath:META-INF/build-info.properties}")
    @ConditionalOnAvailableEndpoint(VersionEndpoint.class)
    public VersionEndpoint versionEndpoint(BuildProperties buildProperties) {
        return new VersionEndpoint(buildProperties);
    }

    @Bean
    //@ConditionalOnResource(resources = "classpath:git.properties")
    @ConditionalOnResource(resources = "${spring.info.build.location:classpath:git.properties}")
    @ConditionalOnAvailableEndpoint(GitCommitHashEndpoint.class)
    public GitCommitHashEndpoint gitCommitHashEndpoint(GitProperties gitProperties) {
        return new GitCommitHashEndpoint(gitProperties.getCommitId());
    }

}
