package com.cengage.mts.boot.ciam;

import lombok.Getter;

import java.util.Arrays;

/**
 * This enum is intended to represent the universe of all possible
 * CIAM user roles.
 *
 * Consumes should use this to write their Authorization business logic
 */
@Getter
//@JsonAdapter(UserRoleJsonAdapter.class)
public enum UserRole {
    STUDENT("student"),
    PRIMARY("primary"),
    INSTRUCTOR("instructor"),
    TA("ta"),
    K12INSTRUCTOR("k12instructor"),
    TAINSTRUCTOR("tainstructor"),
    COINSTRUCTOR("coinstructor"),
    ADMIN("admin"),
    SALES("sales"),
    INTERNAL("internal"),
    EXTERNAL("external");

    private final String role;

    UserRole(final String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return this.role;
    }

    public static UserRole fromString(String role) {
        return Arrays.stream(values())
                .filter(status -> status.role.equalsIgnoreCase(role))
                .findAny()
                .orElseThrow(() -> new IllegalArgumentException("Unknown Role: " + role));
    }

}
