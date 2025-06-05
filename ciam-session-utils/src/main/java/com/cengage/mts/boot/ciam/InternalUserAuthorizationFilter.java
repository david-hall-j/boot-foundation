package com.cengage.mts.boot.ciam;

import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authorization.AuthenticatedAuthorizationManager;
import org.springframework.security.authorization.AuthorizationDecision;
import org.springframework.security.authorization.AuthorizationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.security.web.access.intercept.RequestAuthorizationContext;

import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * Register this bean in your Spring configuration to enable internal user authorization.
 */
@Slf4j
public class InternalUserAuthorizationFilter implements AuthorizationManager<RequestAuthorizationContext> {

    private final AuthorizationManager<RequestAuthorizationContext> authenticationManager = AuthenticatedAuthorizationManager.authenticated();

    private final List<UserRole> INTERNAL_USER_ROLES = List.of(
        UserRole.INTERNAL,
        UserRole.SALES,
        UserRole.ADMIN,
        UserRole.EXTERNAL
    );

    @Override
    public AuthorizationDecision check(Supplier<Authentication> authenticationSupplier, RequestAuthorizationContext requestAuthorizationContext) {

        AuthorizationDecision authenticationCheck = authenticationManager.check(authenticationSupplier, requestAuthorizationContext);
        if (null != authenticationCheck && !authenticationCheck.isGranted()) {
            return new AuthorizationDecision(false);
        }

        // Check if the authentication is an instance of OidcUser
        if (!(authenticationSupplier.get().getPrincipal() instanceof OidcUser oidcUser)) {
            log.warn("Authentication principal is not an OidcUser, cannot authorize internal user access.");
            return new AuthorizationDecision(false);
        }

        Optional<String> userSubTypeOptional = CiamSessionUtils.getClaimAsString(OidcUserClaimsSpec.USER_SUB_TYPE, oidcUser.getClaims());

        final boolean isInternalUser = userSubTypeOptional
                .map(UserRole::fromString)
                .map(INTERNAL_USER_ROLES::contains)
                .orElse(false);

        return  new AuthorizationDecision(isInternalUser);

    }

}
