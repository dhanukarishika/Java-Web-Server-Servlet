package com.bridgelabz.servlet;

import com.bridgelabz.registration.UserRegistration;

public final class LoginValidator {

    private static final String DEMO_USERNAME = "Narayan";
    private static final String DEMO_PASSWORD = "BridgeLabz1@";

    private LoginValidator() {}

    public static boolean validName(String name) {
        return UserRegistration.validName(name);
    }

    public static boolean validPassword(String password) {
        return UserRegistration.validPassword(password);
    }

    public static boolean authenticate(String user, String password) {
        return validName(user)
                && validPassword(password)
                && DEMO_USERNAME.equals(user)
                && DEMO_PASSWORD.equals(password);
    }
}
