package com.cengage.mts.boot.config;

import lombok.SneakyThrows;
import lombok.val;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.env.EnvironmentPostProcessor;
import org.springframework.boot.env.YamlPropertySourceLoader;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.io.ClassPathResource;

import java.util.Arrays;
import java.util.Map;

import static java.util.Objects.requireNonNull;

public class SchoolPropertiesLoader implements EnvironmentPostProcessor {
    private static final YamlPropertySourceLoader LOADER = new YamlPropertySourceLoader();

    private static final String DEFAULT_PROFILE = "default";
    private static final String CLOUD_PROFILE = "cloud";
    private static final String RELEASE_PROFILE = "release";

    private static final Map<String, ProfileProps> PROPERTIES = Map.of(
            DEFAULT_PROFILE, new ProfileProps("schoolDefaultProperties", "school-boot.yaml"),
            CLOUD_PROFILE, new ProfileProps("schoolCloudProperties", "school-boot-cloud.yaml"),
            RELEASE_PROFILE, new ProfileProps("chassisReleaseProperties", "school-boot-release.yaml")
    );

    @Override
    public void postProcessEnvironment(ConfigurableEnvironment environment, SpringApplication application) {
        if (isActive(environment, RELEASE_PROFILE)) {
            load(environment, RELEASE_PROFILE);
        }
        if (isActive(environment, CLOUD_PROFILE)) {
            load(environment, CLOUD_PROFILE);
        }
        load(environment, DEFAULT_PROFILE);
    }

    @SneakyThrows
    private void load(ConfigurableEnvironment environment, String profile) {
        val props = requireNonNull(PROPERTIES.get(profile));
        LOADER.load(props.name(), new ClassPathResource(props.resource()))
                .forEach(propertySource -> environment.getPropertySources().addLast(propertySource));
    }

    private boolean isActive(ConfigurableEnvironment environment, String profile) {
        return Arrays.asList(environment.getActiveProfiles()).contains(profile);
    }

    private record ProfileProps(String name, String resource) {
    }
}
