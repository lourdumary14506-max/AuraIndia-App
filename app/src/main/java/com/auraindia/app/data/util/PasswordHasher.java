package com.auraindia.app.data.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;

public final class PasswordHasher {

    private static final String SALT = "aura_india_v1|";

    private PasswordHasher() {
    }

    public static String hash(String normalizedEmail, String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            String payload = SALT + normalizedEmail + "|" + password;
            byte[] digest = md.digest(payload.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder(digest.length * 2);
            for (byte b : digest) {
                sb.append(String.format(Locale.US, "%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
}
