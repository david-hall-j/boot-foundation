package com.cengage.mts.boot.ciam;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class OidcUserClaimsSpec {

    public static final String SESSION_ID = "sessionId";
    public static final String GUID = "guid";
    public static final String USER_TYPE = "userType";
    public static final String USER_SUB_TYPE = "userSubType";
    public static final String FIRST_NAME = "firstName";
    public static final String LAST_NAME = "lastName";
    public static final String EMAIL = "email";

}
