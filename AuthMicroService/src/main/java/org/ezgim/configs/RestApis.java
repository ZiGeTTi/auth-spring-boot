package org.ezgim.configs;

public class RestApis {
    public static final String DEVELOPMENT = "/dev";
    public static final String VERSION = "/v1";
    public static final String RELEASE = "/prod";
    public static final String AUTH = DEVELOPMENT + VERSION + "/auth";
    public static final String USER = DEVELOPMENT + VERSION + "/user";
    public static final String LOGIN = DEVELOPMENT + VERSION + "/login";
    public static final String REGISTER = DEVELOPMENT + VERSION + "/register";
    public static final String CREATE_USERPROFILE = "/create-user";
}
