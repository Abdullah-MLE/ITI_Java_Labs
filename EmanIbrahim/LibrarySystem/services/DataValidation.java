package services;

import exception.ValidationException;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public final class DataValidation {
    private DataValidation() {}

    public static String hashPassword(String password) {
        try {
            byte[] bytes = MessageDigest.getInstance("SHA-256")
                    .digest(password.getBytes(StandardCharsets.UTF_8));
            StringBuilder result = new StringBuilder();
            for (byte value : bytes) {
                result.append(String.format("%02x", value));
            }
            return result.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 is unavailable", e);
        }
    }

    public static boolean isMatchingPassword(String password, String hash) {
        return hashPassword(password).equals(hash);
    }

    public static void validateUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            throw new ValidationException("Username cannot be empty.");
        }
        if (username.length() < 3 || username.length() > 30) {
            throw new ValidationException("Username must be between 3 and 30 characters.");
        }
    }

    public static void validatePassword(String password) {
        if (password == null || password.length() < 8 || password.length() > 100) {
            throw new ValidationException("Password must be between 8 and 100 characters.");
        }
    }

    public static void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new ValidationException("Name cannot be empty.");
        }
        if (name.trim().length() > 100) {
            throw new ValidationException("Name must be at most 100 characters.");
        }
    }

    public static void validatePhone(String phone) {
        if (phone == null || !phone.matches("\\d{7,15}")) {
            throw new ValidationException("Phone must contain 7 to 15 digits.");
        }
    }

    public static void validateCopies(int copies) {
        if (copies <= 0) {
            throw new ValidationException("The number of copies must be greater than zero.");
        }
    }
}