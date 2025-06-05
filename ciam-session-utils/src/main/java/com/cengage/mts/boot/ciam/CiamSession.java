package com.cengage.mts.boot.ciam;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

@Getter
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
