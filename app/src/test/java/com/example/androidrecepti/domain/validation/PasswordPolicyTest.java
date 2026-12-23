package com.example.androidrecepti.domain.validation;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class PasswordPolicyTest {

    @Test
    public void acceptsValidPasswordAtMinimumLength() {
        assertTrue(PasswordPolicy.isValid("Abcdefg1"));
    }

    @Test
    public void rejectsNull() {
        assertFalse(PasswordPolicy.isValid(null));
    }

    @Test
    public void rejectsEmptyPassword() {
        assertFalse(PasswordPolicy.isValid(""));
    }

    @Test
    public void rejectsTooShortPassword() {
        assertFalse(PasswordPolicy.isValid("Abcdef1"));
    }

    @Test
    public void rejectsPasswordWithoutUppercase() {
        assertFalse(PasswordPolicy.isValid("abcdefg1"));
    }

    @Test
    public void rejectsPasswordWithoutLowercase() {
        assertFalse(PasswordPolicy.isValid("ABCDEFG1"));
    }

    @Test
    public void rejectsPasswordWithoutDigit() {
        assertFalse(PasswordPolicy.isValid("Abcdefgh"));
    }
}
