package org.ezgim.config;

public class RestApis {
    public static final String  ENV = "/dev";
    public static final String VERSION_V1 = "/v1";
    public static final String USERPROFILE = ENV + VERSION_V1 + "/user-profile";
    public static final String CREATE_USERPROFILE =  "/create-user";
    public static final String GET_USERPROFILE = "/get-user/{userId}";
    public static final String GETALL_USERPROFILES = "/getall-users";
}
