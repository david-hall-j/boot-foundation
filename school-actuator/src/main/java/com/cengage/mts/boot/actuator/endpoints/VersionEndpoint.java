package com.cengage.mts.boot.actuator.endpoints;

import com.cengage.mts.boot.actuator.config.SchoolActuatorConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.actuate.endpoint.annotation.Endpoint;
import org.springframework.boot.actuate.endpoint.annotation.ReadOperation;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.info.BuildProperties;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Slf4j
@Component
@ConditionalOnBean(SchoolActuatorConfig.class)
@ConditionalOnProperty("school.boot.actuator.endpoints.version")
@Endpoint(id = "version")
public class VersionEndpoint {

    private final String version;

    public VersionEndpoint(BuildProperties properties) {
        version = Optional.ofNullable(properties).map(BuildProperties::getVersion).orElse("UNKNOWN");
        log.info("VersionEndpoint initialized with {}", version);
    }

    @ReadOperation
    public String version() {
        return version;
    }
}
