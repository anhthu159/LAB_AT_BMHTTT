package week_02;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class AESCTRCipher {
    private static final int KEY_BYTES = 32;
    private static final int NONCE_BYTES = 12;

    private AESCTRCipher() {
    }

    public static String newKey() {
        return CipherUtil.b64(CipherUtil.randomBytes(KEY_BYTES));
    }

    public static String newNonce() {
        return CipherUtil.b64(CipherUtil.randomBytes(NONCE_BYTES));
    }

    public static String encrypt(String plaintext, String keyB64, String nonceB64) throws GeneralSecurityException {
        return CipherUtil.b64(crypt(Cipher.ENCRYPT_MODE, CipherUtil.utf8(plaintext), keyB64, nonceB64));
    }

    public static String decrypt(String ciphertext, String keyB64, String nonceB64) throws GeneralSecurityException {
        return CipherUtil.text(crypt(Cipher.DECRYPT_MODE, CipherUtil.fromB64(ciphertext), keyB64, nonceB64));
    }

    private static byte[] rawNonce(String nonceB64) {
        return CipherUtil.requireLength(CipherUtil.fromB64(nonceB64), NONCE_BYTES, "Nonce (Base64)");
    }

    private static byte[] crypt(int mode, byte[] data, String keyB64, String nonceB64)
            throws GeneralSecurityException {
        byte[] key = CipherUtil.requireLength(CipherUtil.fromB64(keyB64), KEY_BYTES, "Key AES (Base64)");
        byte[] counterBlock = Arrays.copyOf(rawNonce(nonceB64), 16);
        counterBlock[15] = 1;
        Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
        cipher.init(mode, new SecretKeySpec(key, "AES"), new IvParameterSpec(counterBlock));
        return cipher.doFinal(data);
    }

    public static String toFile(String nonceB64, String ciphertext) {
        rawNonce(nonceB64);
        if (CipherUtil.fromB64(ciphertext).length == 0) {
            throw new IllegalArgumentException("Chưa có bản mã AES-CTR để lưu.");
        }
        return CipherTextFile.format("NONCE", nonceB64, ciphertext);
    }

    public static String[] fromFile(String content) {
        String[] parts = CipherTextFile.parse("NONCE", content);
        rawNonce(parts[0]);
        CipherUtil.fromB64(parts[1]);
        return parts;
    }
}
