package com.bridgelabz.servlet;

import org.junit.Test;
import static org.junit.Assert.*;

public class LoginValidatorTest {

    @Test
    public void predefinedLoginWorks() {
        assertTrue(LoginValidator.authenticate("Narayan", "BridgeLabz1@"));
        assertFalse(LoginValidator.authenticate("Narayan", "wrong"));
        assertFalse(LoginValidator.authenticate("Someone", "BridgeLabz1@"));
        assertFalse(LoginValidator.authenticate(null, null));
    }
}
