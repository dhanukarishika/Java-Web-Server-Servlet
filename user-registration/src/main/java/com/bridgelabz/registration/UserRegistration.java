package com.bridgelabz.registration;

public final class UserRegistration {

    private UserRegistration() {}

    public static boolean validName(String name) {
        return name != null
                && name.matches("[A-Z][a-zA-Z]{2,}");
    }

    public static boolean validPassword(String password) {
        return password != null
                && password.matches(
                    "^(?=.{8,}$)(?=.*[A-Z])(?=.*[0-9])[a-zA-Z0-9]*[^a-zA-Z0-9\\s][a-zA-Z0-9]*$"
                );
    }
}
