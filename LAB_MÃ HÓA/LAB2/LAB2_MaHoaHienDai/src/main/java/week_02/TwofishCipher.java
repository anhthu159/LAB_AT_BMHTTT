package week_02;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import org.bouncycastle.crypto.engines.TwofishEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

public final class TwofishCipher {
    private static final int BLOCK_BYTES = 16;

    private TwofishCipher() {
    }

    public static String newIv() {
        return CipherUtil.hex(CipherUtil.randomBytes(BLOCK_BYTES));
    }

    public static String encrypt(String plaintext, String key, String ivHex) throws Exception {
        return CipherUtil.b64(run(true, CipherUtil.utf8(plaintext), key, ivHex));
    }

    public static String decrypt(String ciphertext, String key, String ivHex) throws Exception {
        return CipherUtil.text(run(false, checkedCiphertext(ciphertext), key, ivHex));
    }

    private static byte[] checkedCiphertext(String ciphertext) {
        byte[] data = CipherUtil.fromB64(ciphertext);
        if (data.length == 0 || data.length % BLOCK_BYTES != 0) {
            throw new IllegalArgumentException("Bản mã Twofish-CBC phải có độ dài là bội số dương của 16 byte.");
        }
        return data;
    }

    private static byte[] rawIv(String ivHex) {
        return CipherUtil.requireLength(CipherUtil.fromHex(ivHex), BLOCK_BYTES, "IV Twofish (HEX)");
    }

    private static byte[] run(boolean encrypt, byte[] input, String key, String ivHex) throws Exception {
        CipherUtil.requireKey(key);
        byte[] rawKey = MessageDigest.getInstance("SHA-256").digest(CipherUtil.utf8(key));
        byte[] iv = rawIv(ivHex);
        var cipher = new PaddedBufferedBlockCipher(CBCBlockCipher.newInstance(new TwofishEngine()));
        cipher.init(encrypt, new ParametersWithIV(new KeyParameter(rawKey), iv));
        byte[] output = new byte[cipher.getOutputSize(input.length)];
        int outputLength = cipher.processBytes(input, 0, input.length, output, 0);
        try {
            outputLength += cipher.doFinal(output, outputLength);
        } catch (org.bouncycastle.crypto.InvalidCipherTextException ex) {
            throw new GeneralSecurityException("Đệm PKCS7 không hợp lệ.", ex);
        }
        return Arrays.copyOf(output, outputLength);
    }

    public static String toFile(String ivHex, String ciphertext) {
        rawIv(ivHex);
        checkedCiphertext(ciphertext);
        return CipherTextFile.format("IV", ivHex, ciphertext);
    }

    public static String[] fromFile(String content) {
        String[] parts = CipherTextFile.parse("IV", content);
        rawIv(parts[0]);
        checkedCiphertext(parts[1]);
        return parts;
    }
}
