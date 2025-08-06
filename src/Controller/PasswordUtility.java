package Controller;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

/* This is a utility function that was created 
 * to handle password hashing and salting.
 * It provides methods to generate a salt, hash a password with that salt, 
 * and verify a password against a stored hash.
 */

public class PasswordUtility {

    /**
     * Generates a random salt for password hashing.
     * @return A Base64 encoded string representing the salt.
     */

    public static String getSalt() {
        SecureRandom sr = new SecureRandom();
        byte[] salt = new byte[16];
        sr.nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }
    /**
     * Hashes a password using SHA-256 algorithm with the provided salt. 
     * SHA-256 was chosen for its balance of security and performance and the fact that it is widely used in secure applications.
     * @param password The password to hash.
     * @param salt The salt to use for hashing.
     * @return A Base64 encoded string representing the hashed password.
     * @throws Exception If an error occurs during hashing.
     */

    public static String hashPassword(String password, String salt) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        md.update(salt.getBytes());
        byte[] hashed = md.digest(password.getBytes());
        return Base64.getEncoder().encodeToString(hashed);
    }

    /**
     * Verifies a password against a stored hash and salt.
     * @param password The password to verify.
     * @param salt The salt used during hashing.
     * @param hash The stored hash to compare against.
     * @return True if the password matches the hash, false otherwise.
     * @throws Exception If an error occurs during verification.
     */

    public static boolean verifyPassword(String password, String salt, String hash) throws Exception {
        return hashPassword(password, salt).equals(hash);
    }
}