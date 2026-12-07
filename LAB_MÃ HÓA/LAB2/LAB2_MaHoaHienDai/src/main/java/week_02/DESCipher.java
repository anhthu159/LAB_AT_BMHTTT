package week_02;

import java.security.GeneralSecurityException;

public final class DESCipher {
    private DESCipher() {
    }

    public static String encrypt(String plaintext, String key) throws GeneralSecurityException {
        return CbcCipher.encrypt(plaintext, key, "DES", 8);
    }

    public static String decrypt(String ciphertext, String key) throws GeneralSecurityException {
        return CbcCipher.decrypt(ciphertext, key, "DES", 8);
    }
}
