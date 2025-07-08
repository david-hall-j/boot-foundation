package com.cengage.mts.boot.actuator.endpoints;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.actuate.endpoint.annotation.Endpoint;
import org.springframework.boot.actuate.endpoint.annotation.ReadOperation;
import org.springframework.boot.info.BuildProperties;

import java.util.Optional;

@Slf4j
@Endpoint(id = "version")
public class VersionEndpoint {

    private final String version;

    public VersionEndpoint(BuildProperties buildProperties) {
        this.version = Optional.ofNullable(buildProperties).map(BuildProperties::getVersion).orElse("UNKNOWN");
        log.info("VersionEndpoint initialized with {}", version);
    }

    @ReadOperation
    public String version() {
        return version;
    }

}
