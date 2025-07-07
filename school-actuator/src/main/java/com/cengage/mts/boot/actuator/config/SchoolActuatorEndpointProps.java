package com.cengage.mts.boot.actuator.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties("school.boot.actuator.endpoints")
public class SchoolActuatorEndpointProps {

    private boolean version;
    private boolean commithash;

}
