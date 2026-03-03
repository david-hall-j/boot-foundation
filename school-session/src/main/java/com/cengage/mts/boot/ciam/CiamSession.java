package com.cengage.mts.boot.ciam;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import io.swagger.v3.oas.annotations.Hidden;

@Getter
@Hidden
@Builder(access = AccessLevel.PACKAGE)
public class CiamSession {

    private String guid;
    //private String userType;
    //private String userSubType;
    private UserRole userRole;
    private UserRole userSubRole; // Nullable
    private String firstName;
    private String lastName;
    private String email;

}
