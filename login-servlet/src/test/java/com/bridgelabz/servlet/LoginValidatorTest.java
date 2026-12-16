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

    @Test
    public void nameValidationWorks() {
        assertTrue(LoginValidator.validName("Narayan"));
        assertTrue(LoginValidator.validName("Rishika"));
        assertFalse(LoginValidator.validName("narayan"));
        assertFalse(LoginValidator.validName("Na"));
        assertFalse(LoginValidator.validName("123"));
        assertFalse(LoginValidator.validName(null));
    }

    @Test
    public void passwordValidationWorks() {
        assertTrue(LoginValidator.validPassword("BridgeLabz1@"));
        assertFalse(LoginValidator.validPassword("Ab1@"));
        assertFalse(LoginValidator.validPassword("bridgelabz1@"));
        assertFalse(LoginValidator.validPassword("BridgeLabz@"));
        assertFalse(LoginValidator.validPassword("BridgeLabz1"));
        assertFalse(LoginValidator.validPassword("BridgeLabz1@@"));
        assertFalse(LoginValidator.validPassword(null));
    }
}
