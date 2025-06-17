package com.cengage.mts.boot.ciam;

import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;
import java.util.Optional;

@Slf4j
@NoArgsConstructor(access = lombok.AccessLevel.PRIVATE)
public class CiamSessionUtils {

    public static UserRole resolveRole(String userType) {

        final UserRole userRole;
        try {
            userRole = UserRole.fromString(userType);
        } catch (IllegalArgumentException e) {
            log.error("Unable to parse user userType \"{}\" from id token.", userType);
            throw new IllegalArgumentException("Invalid userType", e);
        }

        return userRole;

    }

    public static String getClaimAsStringOrDefault(String claimKey, Map<String, Object> claims) {
        return getClaimAsString(claimKey, claims).orElse("");
    }

    public static Optional<String> getClaimAsString(String claimKey, Map<String, Object> claims) {
        if (claims == null || claims.isEmpty()) {
            return Optional.empty();
        }
        Object value = claims.get(claimKey);
        if (value == null) {
            return Optional.empty();
        }
        if (!(value instanceof String valueAsString)) {
            log.warn("Claim '{}' is not a String, but of type: {}", claimKey, value.getClass().getName());
            return Optional.empty();
        }
        // Safe to cast since we checked the type
        if (valueAsString.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(valueAsString);
    }


}
