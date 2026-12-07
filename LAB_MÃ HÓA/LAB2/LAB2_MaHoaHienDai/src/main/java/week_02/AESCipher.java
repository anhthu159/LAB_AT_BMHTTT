package week_02;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class AESCipher {
    private static final int SALT_BYTES = 16;
    private static final int NONCE_BYTES = 12;
    private static final int TAG_BYTES = 16;
    private static final int HEADER_BYTES = SALT_BYTES + NONCE_BYTES;
    private static final int ITERATIONS = 120_000;

    private AESCipher() {
    }

    public static String encrypt(String plaintext, String password) throws GeneralSecurityException {
        byte[] salt = CipherUtil.randomBytes(SALT_BYTES);
        byte[] nonce = CipherUtil.randomBytes(NONCE_BYTES);
        byte[] encrypted = cipher(Cipher.ENCRYPT_MODE, password, salt, nonce).doFinal(CipherUtil.utf8(plaintext));
        return CipherUtil.b64(CipherUtil.concat(CipherUtil.concat(salt, nonce), encrypted));
    }

    public static String decrypt(String ciphertext, String password) throws GeneralSecurityException {
        byte[] data = CipherUtil.fromB64(ciphertext);
        if (data.length < HEADER_BYTES + TAG_BYTES) {
            throw new IllegalArgumentException("Bản mã AES-GCM quá ngắn hoặc bị hỏng.");
        }
        byte[] salt = Arrays.copyOf(data, SALT_BYTES);
        byte[] nonce = Arrays.copyOfRange(data, SALT_BYTES, HEADER_BYTES);
        return CipherUtil.text(cipher(Cipher.DECRYPT_MODE, password, salt, nonce)
                .doFinal(data, HEADER_BYTES, data.length - HEADER_BYTES));
    }

    private static Cipher cipher(int mode, String password, byte[] salt, byte[] nonce)
            throws GeneralSecurityException {
        CipherUtil.requireKey(password);
        char[] chars = password.toCharArray();
        byte[] key;
        try {
            key = CipherUtil.pbkdf2(chars, salt, ITERATIONS, 256);
        } finally {
            Arrays.fill(chars, '\0');
        }
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(mode, new SecretKeySpec(key, "AES"), new GCMParameterSpec(TAG_BYTES * 8, nonce));
            return cipher;
        } finally {
            Arrays.fill(key, (byte) 0);
        }
    }
}
