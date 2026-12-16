package com.bridgelabz.registration;

import org.junit.Test;
import static org.junit.Assert.*;

public class UserRegistrationTest {

    @Test
    public void validNameTest() {
        assertTrue(UserRegistration.validName("Rishika"));
        assertFalse(UserRegistration.validName("rishika"));
        assertFalse(UserRegistration.validName("Ri"));
        assertFalse(UserRegistration.validName(null));
    }

    @Test
    public void validPasswordTest() {
        assertTrue(UserRegistration.validPassword("BridgeLabz1@"));
        assertFalse(UserRegistration.validPassword("Ab1@"));
        assertFalse(UserRegistration.validPassword("bridgelabz1@"));
        assertFalse(UserRegistration.validPassword("BridgeLabz@"));
        assertFalse(UserRegistration.validPassword("BridgeLabz1"));
        assertFalse(UserRegistration.validPassword("BridgeLabz1@@"));
        assertFalse(UserRegistration.validPassword("BridgeLabz1 "));
        assertFalse(UserRegistration.validPassword(null));
    }
}
