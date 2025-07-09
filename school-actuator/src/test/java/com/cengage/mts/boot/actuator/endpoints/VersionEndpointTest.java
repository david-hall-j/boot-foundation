package com.cengage.mts.boot.actuator.endpoints;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.info.BuildProperties;

import java.util.Properties;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
public class VersionEndpointTest {

    private BuildProperties buildProperties;

    @BeforeEach
    void setUp() {
        Properties properties = new Properties();
        properties.setProperty("version", "1.0.0");
        buildProperties = new BuildProperties(properties);
    }

    @Test
    void getVersion() {
        final VersionEndpoint endpoint = new VersionEndpoint(buildProperties);
        assertThat(endpoint.version()).isEqualTo("1.0.0");
    }

    @Test
    void getVersionWhenNotSet() {
        final VersionEndpoint endpoint = new VersionEndpoint(new BuildProperties(new Properties()));
        assertThat(endpoint.version()).isEqualTo("UNKNOWN");
    }

    @Test
    void getVersionWhenNoProps() {
        final VersionEndpoint endpoint = new VersionEndpoint(null);
        assertThat(endpoint.version()).isEqualTo("UNKNOWN");
    }
}
