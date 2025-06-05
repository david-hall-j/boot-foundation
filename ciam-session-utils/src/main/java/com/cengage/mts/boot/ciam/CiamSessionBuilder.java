package com.cengage.mts.boot.ciam;

import lombok.extern.slf4j.Slf4j;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;

import java.util.Map;

import static com.cengage.mts.boot.ciam.CiamSessionUtils.getClaimAsStringOrDefault;
import static com.cengage.mts.boot.ciam.CiamSessionUtils.resolveRole;

@Slf4j
public class CiamSessionBuilder {

    /**
     * Builds an CiamSession from the provided OidcUser.
     *
     * This is just an abstraction  / simplification of the data located in the SecurityContext
     * so that consumers don't need to rewrite the same wordy code to extract commonly used data,
     * like the guid and userType.
     *
     */
    public static CiamSession buildSession(OidcUser oidcUser) {

        log.info("********** Building CiamSession from OidcUser");

        // Assumes that this is an OIDC authentication

        final Map<String, Object> idTokenClaims = oidcUser.getIdToken().getClaims();

        final String guid = getClaimAsStringOrDefault(OidcUserClaimsSpec.GUID, idTokenClaims);
        final String userType = getClaimAsStringOrDefault(OidcUserClaimsSpec.USER_TYPE, idTokenClaims);
        final String userSubType = getClaimAsStringOrDefault(OidcUserClaimsSpec.USER_SUB_TYPE, idTokenClaims);

        final UserRole userRole = ! userType.isEmpty() ? resolveRole(userType) : null;
        final UserRole userSubRole = !userSubType.isEmpty() ? resolveRole(userSubType) : null;

        final String firstName = getClaimAsStringOrDefault(OidcUserClaimsSpec.FIRST_NAME, idTokenClaims);
        final String lastName = getClaimAsStringOrDefault(OidcUserClaimsSpec.LAST_NAME, idTokenClaims);
        final String email = getClaimAsStringOrDefault(OidcUserClaimsSpec.EMAIL, idTokenClaims);

        return CiamSession.builder()
                .guid(guid)
                .userRole(userRole)
                .userSubRole(userSubRole)
                .firstName(firstName)
                .lastName(lastName)
                .email(email)
                .build();
    }

}
