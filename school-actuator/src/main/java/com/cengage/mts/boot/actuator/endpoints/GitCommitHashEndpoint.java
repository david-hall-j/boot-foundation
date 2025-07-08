package com.cengage.mts.boot.actuator.endpoints;

import lombok.AllArgsConstructor;
import org.springframework.boot.actuate.endpoint.annotation.Endpoint;
import org.springframework.boot.actuate.endpoint.annotation.ReadOperation;

@Endpoint(id="commithash")
@AllArgsConstructor
public class GitCommitHashEndpoint {

    private final String commitHash;

    /**
     * Get the current commit of this project.
     *
     * @return The commit hash.
     */
    @ReadOperation
    public String getCommitHash() {
        return commitHash;
    }
}