package com.example.authenservice.util;

import java.security.SecureRandom;

public class PasswordUtil {

    private static final String UPPER = "ABCDEFGHJKLMNPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijkmnopqrstuvwxyz";
    private static final String DIGITS = "23456789";
    private static final String SPECIAL = "@#$_";

    private static final String ALL = UPPER + LOWER + DIGITS + SPECIAL;

    private static final SecureRandom random = new SecureRandom();

    public static String generateTempPassword() {
        int length = 12;
        StringBuilder password = new StringBuilder(length);

        // Ensure password complexity
        password.append(randomChar(UPPER));
        password.append(randomChar(LOWER));
        password.append(randomChar(DIGITS));
        password.append(randomChar(SPECIAL));

        // Fill remaining characters
        for (int i = 4; i < length; i++) {
            password.append(randomChar(ALL));
        }

        // Shuffle characters
        return shuffle(password.toString());
    }

    private static char randomChar(String source) {
        return source.charAt(random.nextInt(source.length()));
    }

    private static String shuffle(String input) {
        char[] chars = input.toCharArray();
        for (int i = chars.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            char temp = chars[i];
            chars[i] = chars[j];
            chars[j] = temp;
        }
        return new String(chars);
    }
}