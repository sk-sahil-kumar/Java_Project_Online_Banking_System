package com.bank.util;

import org.mindrot.jbcrypt.BCrypt;

/**
 * Password hashing utility using BCrypt
 * Uses jBCrypt library for secure password hashing
 */
public class PasswordHasher {
    private static final int ROUNDS = 10; // BCrypt cost factor (2^10 iterations)

    /**
     * Hash a password using BCrypt
     * @param password Plain text password
     * @return BCrypt hashed password
     */
    public static String hashPassword(String password) {
        return BCrypt.hashpw(password, BCrypt.gensalt(ROUNDS));
    }

    /**
     * Verify a password against a stored BCrypt hash
     * @param password Plain text password to verify
     * @param storedHash Stored BCrypt hash
     * @return true if password matches, false otherwise
     */
    public static boolean verifyPassword(String password, String storedHash) {
        try {
            if (password == null || storedHash == null) {
                return false;
            }
            return BCrypt.checkpw(password, storedHash);
        } catch (Exception e) {
            return false;
        }
    }
}

