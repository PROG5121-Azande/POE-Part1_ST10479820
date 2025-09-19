package com.mycompany.poe_part1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Registration_PageTest {

    // ---------- Username Tests ----------
    @Test
    void testValidUsername() {
        assertTrue(Registration_Page.isValidUsername("kyl_1"),
                "Welcome <user first name>, <user last name> it is great to see you");
    }

    @Test
    void testInvalidUsernameTooLong() {
        assertFalse(Registration_Page.isValidUsername("kyle!!!!!!!"),
                "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length");
    }

    @Test
    void testInvalidUsernameNoUnderscore() {
        assertFalse(Registration_Page.isValidUsername("kyle!!!!!!!"),
                "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length");
    }

    // ---------- Password Tests ----------
    @Test
    void testValidPassword() {
        assertTrue(Registration_Page.isValidPassword("Ch&&sec@ke99!"),
                "Password successfully captured");
    }

    @Test
    void testInvalidPasswordTooShort() {
        assertFalse(Registration_Page.isValidPassword("PASS"),
                "Password is not correcly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");
    }

    @Test
    void testInvalidPasswordNoUppercase() {
        assertFalse(Registration_Page.isValidPassword("password"),
                "Password is not correcly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");
    }

    @Test
    void testInvalidPasswordNoDigit() {
        assertFalse(Registration_Page.isValidPassword("Password!"),
                "Password is not correcly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");
    }

    @Test
    void testInvalidPasswordNoSpecialChar() {
        assertFalse(Registration_Page.isValidPassword("Password1"),
                "Password is not correcly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");
    }

    // ---------- Cellphone Tests ----------
    @Test
    void testValidCell() {
        assertTrue(Registration_Page.isValidCell("+27838968976"),
                "Cell number successfully captured");
    }

    @Test
    void testInvalidCellNoPlus() {
        assertFalse(Registration_Page.isValidCell("278966553"),
                "Cell number is incorrectly formatted or does not contain an international code, please correct the number and try again");
    }

    @Test
    void testInvalidCellTooShort() {
        assertFalse(Registration_Page.isValidCell("+27123"),
                "Cell number is incorrectly formatted or does not contain an international code, please correct the number and try again");
    }

    // ---------- Register User Tests ----------
    @Test
    void testRegisterUserSuccess() {
        String result = Registration_Page.registerUser("ab_", "Passw0rd!", "John", "Doe");
        assertEquals("User registered successfully", result);
        assertEquals("ab_", Registration_Page.Username);
        assertEquals("Passw0rd!", Registration_Page.Password);
        assertEquals("John", Registration_Page.FirstName);
        assertEquals("Doe", Registration_Page.LastName);
    }

    @Test
    void testRegisterUserInvalidUsername() {
        String result = Registration_Page.registerUser("abcdef", "Passw0rd!", "Jane", "Smith");
        assertEquals("Username is incorrectly formatted", result);
    }

    @Test
    void testRegisterUserInvalidPassword() {
        String result = Registration_Page.registerUser("ab_", "password", "Jane", "Smith");
        assertEquals("Password does not meet complexity requirements", result);
    }

    // ---------- Login Tests ----------
    @Test
    void testLoginUserSuccess() {
        Registration_Page.registerUser("ab_", "Passw0rd!", "Alice", "Wonder");
        assertTrue(Registration_Page.loginUser("ab_", "Passw0rd!"),
                "Login should succeed with correct credentials");
    }

    @Test
    void testLoginUserWrongPassword() {
        Registration_Page.registerUser("ab_", "Passw0rd!", "Alice", "Wonder");
        assertFalse(Registration_Page.loginUser("ab_", "WrongPass!"),
                "Login should fail with incorrect password");
    }

    @Test
    void testLoginUserWrongUsername() {
        Registration_Page.registerUser("ab_", "Passw0rd!", "Alice", "Wonder");
        assertFalse(Registration_Page.loginUser("wrong_", "Passw0rd!"),
                "Login should fail with incorrect username");
    }
}
