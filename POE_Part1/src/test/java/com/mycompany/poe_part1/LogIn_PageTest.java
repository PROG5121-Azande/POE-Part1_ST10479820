package com.mycompany.poe_part1;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LogIn_PageTest {

    @BeforeAll
    public static void setup() {
        // Simulate a registered user
        Registration_Page.Username = "testUser";
        Registration_Page.Password = "12345";
        Registration_Page.FirstName = "John";
        Registration_Page.LastName = "Doe";
    }

    @Test
    public void testLoginSuccess() {
        boolean result = Registration_Page.loginUser("testUser", "12345");
        assertTrue(result, "Login should succeed with correct credentials");
    }

    @Test
    public void testLoginFailWrongPassword() {
        boolean result = Registration_Page.loginUser("testUser", "wrongPass");
        assertFalse(result, "Login should fail with incorrect password");
    }

    @Test
    public void testLoginFailWrongUsername() {
        boolean result = Registration_Page.loginUser("wrongUser", "12345");
        assertFalse(result, "Login should fail with incorrect username");
    }

    @Test
    public void testLoginFailEmptyFields() {
        boolean result = Registration_Page.loginUser("", "");
        assertFalse(result, "Login should fail with empty username and password");
    }
}
