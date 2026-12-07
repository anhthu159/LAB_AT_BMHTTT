package week_02;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/** DES và DESede có cùng cách đóng gói IV và bản mã CBC. */
final class CbcCipher {
    private static final int BLOCK_BYTES = 8;

    private CbcCipher() {
    }

    static String encrypt(String plaintext, String key, String algorithm, int keyBytes)
            throws GeneralSecurityException {
        byte[] iv = CipherUtil.randomBytes(BLOCK_BYTES);
        byte[] encrypted = cipher(Cipher.ENCRYPT_MODE, key, algorithm, keyBytes, iv)
                .doFinal(CipherUtil.utf8(plaintext));
        return CipherUtil.b64(CipherUtil.concat(iv, encrypted));
    }

    static String decrypt(String ciphertext, String key, String algorithm, int keyBytes)
            throws GeneralSecurityException {
        byte[] data = CipherUtil.fromB64(ciphertext);
        if (data.length < 2 * BLOCK_BYTES || data.length % BLOCK_BYTES != 0) {
            throw new IllegalArgumentException("Bản mã CBC phải gồm IV và ít nhất một khối 8 byte.");
        }
        byte[] iv = Arrays.copyOf(data, BLOCK_BYTES);
        return CipherUtil.text(cipher(Cipher.DECRYPT_MODE, key, algorithm, keyBytes, iv)
                .doFinal(data, BLOCK_BYTES, data.length - BLOCK_BYTES));
    }

    private static Cipher cipher(int mode, String key, String algorithm, int keyBytes, byte[] iv)
            throws GeneralSecurityException {
        CipherUtil.requireKey(key);
        byte[] rawKey = CipherUtil.requireLength(CipherUtil.utf8(key), keyBytes, "Khóa " + algorithm);
        Cipher cipher = Cipher.getInstance(algorithm + "/CBC/PKCS5Padding");
        cipher.init(mode, new SecretKeySpec(rawKey, algorithm), new IvParameterSpec(iv));
        return cipher;
    }
}
