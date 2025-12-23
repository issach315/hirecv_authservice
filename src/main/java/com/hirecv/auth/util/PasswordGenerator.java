package com.hirecv.auth.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * Utility class to generate BCrypt password hashes
 * Run this to generate a password hash for the super admin
 */
public class PasswordGenerator {

    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(10);

        // Generate hash for "admin123"
        String password = "admin123";
        String encodedPassword = encoder.encode(password);

        System.out.println("========================================");
        System.out.println("Password: " + password);
        System.out.println("Encoded: " + encodedPassword);
        System.out.println("========================================");
        System.out.println("\nUse this in your SQL INSERT:");
        System.out.println("INSERT INTO users (user_email, user_password, first_name, last_name, user_role, is_active, is_email_verified, created_at)");
        System.out.println("VALUES ('superadmin@hirecv.com', '" + encodedPassword + "', 'Super', 'Admin', 'SUPER_ADMIN', 1, 1, NOW());");
        System.out.println("========================================");

        // Test the encoding works
        boolean matches = encoder.matches(password, encodedPassword);
        System.out.println("\nVerification: " + (matches ? "✓ Password matches!" : "✗ Password does not match"));
    }
}