
package umt.stepin.util;

import java.security.SecureRandom;
import java.security.spec.KeySpec;
import java.util.Base64;
import java.security.MessageDigest;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class PasswordUtil {

    public static String hashPassword(String password)
            throws Exception {

        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);

        KeySpec spec = new PBEKeySpec(
            password.toCharArray(),
            salt,
            65536,
            256
        );

        SecretKeyFactory factory =
            SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

        byte[] hash = factory.generateSecret(spec).getEncoded();

        return Base64.getEncoder().encodeToString(salt)
                + ":"
                + Base64.getEncoder().encodeToString(hash);
    }

    public static boolean verifyPassword(
            String password, String storedHash) throws Exception {

        if (storedHash == null || storedHash.trim().isEmpty()) {
            return false;
        }

        String[] parts = storedHash.trim().split(":", -1);

        if (parts.length != 2) {
            return false;
        }

        byte[] salt;
        byte[] expectedHash;

        try {
            salt = decodeBase64(parts[0]);
            expectedHash = decodeBase64(parts[1]);
        } catch (IllegalArgumentException e) {
            return false;
        }

        KeySpec spec = new PBEKeySpec(
            password.toCharArray(),
            salt,
            65536,
            256
        );

        SecretKeyFactory factory =
            SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

        byte[] actualHash = factory.generateSecret(spec).getEncoded();

        return MessageDigest.isEqual(expectedHash, actualHash);
    }

    private static byte[] decodeBase64(String value) {

        try {
            return Base64.getDecoder().decode(value);
        } catch (IllegalArgumentException e) {
            return Base64.getUrlDecoder().decode(value);
        }
    }
}
