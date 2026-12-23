package com.example.androidrecepti.domain.validation;

/** Validation shared by registration and profile editing. */
public final class ProfilePolicy {

    public static final int MAX_REGION_LENGTH = 80;
    public static final int MAX_BIO_LENGTH = 500;

    private ProfilePolicy() {
    }

    public static String normalize(String value) {
        return value == null ? "" : value.trim();
    }

    public static boolean isValidRegion(String value, boolean required) {
        String region = normalize(value);
        if (region.isEmpty()) {
            return !required;
        }
        if (region.length() > MAX_REGION_LENGTH) {
            return false;
        }
        for (int i = 0; i < region.length(); i++) {
            if (Character.isISOControl(region.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static boolean isValidBio(String value) {
        return normalize(value).length() <= MAX_BIO_LENGTH;
    }
}
