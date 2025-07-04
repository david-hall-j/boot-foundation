package com.cengage.mts.boot.actuator.endpoints;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.actuate.endpoint.annotation.Endpoint;
import org.springframework.boot.actuate.endpoint.annotation.ReadOperation;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.support.PropertySourcesPlaceholderConfigurer;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@ConditionalOnBean(PropertySourcesPlaceholderConfigurer.class)
@ConditionalOnProperty("school.boot.actuator.endpoints.commithash")
@Endpoint(id="commithash")
public class GitCommitHashEndpoint {

    private final String commitHash;

    /**
     * Creates the endpoint data.
     *
     * @param commitHash The current commit of this project. This is generated automatically by
     *                   git-commit-id-maven-plugin, which is included in JAX-RS Boot. The value will be
     *                   stored within git.properties.
     */
    public GitCommitHashEndpoint(@Value("${git.commit.id}") String commitHash) {
        this.commitHash = commitHash;
    }

    /**
     * Get the current commit of this project.
     *
     * @return The commit hash.
     */
    @ReadOperation
    @Bean
    public String getCommitHash() {
        return commitHash;
    }
}