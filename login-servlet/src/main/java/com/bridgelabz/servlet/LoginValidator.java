package com.bridgelabz.servlet;

public final class LoginValidator {

    private static final String DEMO_USERNAME = "Narayan";
    private static final String DEMO_PASSWORD = "BridgeLabz1@";

    private LoginValidator() {}

    public static boolean authenticate(String user, String password) {
        return DEMO_USERNAME.equals(user)
                && DEMO_PASSWORD.equals(password);
    }
}
