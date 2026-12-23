package com.example.androidrecepti.domain.validation;

import org.junit.Test;
import static org.junit.Assert.*;

public class ProfilePolicyTest {

    @Test public void registrationRegionMayBeEmpty() {
        assertTrue(ProfilePolicy.isValidRegion(null, false));
        assertTrue(ProfilePolicy.isValidRegion("   ", false));
    }

    @Test public void editingRequiresRegion() {
        assertFalse(ProfilePolicy.isValidRegion("", true));
        assertFalse(ProfilePolicy.isValidRegion("   ", true));
    }

    @Test public void regionAcceptsInternationalNames() {
        assertTrue(ProfilePolicy.isValidRegion("  Šumadija  ", true));
        assertTrue(ProfilePolicy.isValidRegion("São Paulo", true));
    }

    @Test public void regionRejectsMultipleLines() {
        assertFalse(ProfilePolicy.isValidRegion("Novi\nSad", true));
    }

    @Test public void regionLengthBoundary() {
        assertTrue(ProfilePolicy.isValidRegion(repeat(80), true));
        assertFalse(ProfilePolicy.isValidRegion(repeat(81), true));
    }

    @Test public void biographyIsOptionalAndMultiline() {
        assertTrue(ProfilePolicy.isValidBio(null));
        assertTrue(ProfilePolicy.isValidBio("Volim kuvanje.\nI putovanja."));
    }

    @Test public void biographyLengthBoundary() {
        assertTrue(ProfilePolicy.isValidBio(repeat(500)));
        assertFalse(ProfilePolicy.isValidBio(repeat(501)));
    }

    private String repeat(int length) {
        char[] chars = new char[length];
        java.util.Arrays.fill(chars, 'a');
        return new String(chars);
    }
}
