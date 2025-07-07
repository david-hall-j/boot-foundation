package com.cengage.mts.boot.actuator.config;

import com.cengage.mts.boot.actuator.endpoints.GitCommitHashEndpoint;
import com.cengage.mts.boot.actuator.endpoints.VersionEndpoint;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.actuate.autoconfigure.endpoint.web.WebEndpointAutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnResource;
import org.springframework.boot.info.BuildProperties;
import org.springframework.boot.info.GitProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
// This conditional checks that the consuming context
// has the spring-boot-starter-actuator dependency on the classpath
@ConditionalOnClass(WebEndpointAutoConfiguration.class)
public class SchoolActuatorAutoConfig {

    @Bean
    public SchoolActuatorEndpointProps schoolActuatorProps() {
        return new SchoolActuatorEndpointProps();
    }

    @Bean
    @ConditionalOnResource(resources = "classpath:META-INF/build-info.properties")
    // If required metadata is present, the endpoint will be enabled. Consumer must opt out if desired
    @ConditionalOnProperty(value = "school.boot.actuator.endpoints.version", matchIfMissing = true)
    public VersionEndpoint versionEndpoint(BuildProperties buildProperties) {
        return new VersionEndpoint(buildProperties);
    }

    @Bean
    @ConditionalOnResource(resources = "classpath:git.properties")
    // If required metadata is present, the endpoint will be enabled. Consumer must opt out if desired
    @ConditionalOnProperty(value = "school.boot.actuator.endpoints.commithash", matchIfMissing = true)
    public GitCommitHashEndpoint gitCommitHashEndpoint(GitProperties gitProperties) {
        return new GitCommitHashEndpoint(gitProperties.getCommitId());
    }

}
