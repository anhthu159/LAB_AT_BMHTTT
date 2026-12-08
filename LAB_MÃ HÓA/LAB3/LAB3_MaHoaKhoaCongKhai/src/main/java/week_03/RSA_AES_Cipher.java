package week_03;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/** Hệ mã lai AES-256-GCM với khóa phiên được bọc bằng RSA-2048 OAEP-SHA256. */
public final class RSA_AES_Cipher {
    private static final int RSA_BITS = 2048;
    private static final int WRAPPED_KEY_BYTES = RSA_BITS / 8;
    private static final int DATA_OFFSET = WRAPPED_KEY_BYTES + CryptoSupport.GCM_NONCE_BYTES;

    private final RSACipher rsa = new RSACipher();

    public void generateKeys() throws GeneralSecurityException {
        rsa.generateKeys(RSA_BITS);
    }

    public String encrypt(String plaintext) throws GeneralSecurityException {
        byte[] aesKey = CryptoSupport.randomBytes(CryptoSupport.AES_KEY_BYTES);
        try {
            byte[] wrappedKey = rsa.encryptBytes(aesKey);
            byte[] nonce = CryptoSupport.randomBytes(CryptoSupport.GCM_NONCE_BYTES);
            byte[] cipher = CryptoSupport.gcmEncrypt(aesKey, nonce, CryptoSupport.utf8(plaintext));
            return CryptoSupport.b64(CryptoSupport.concat(wrappedKey, nonce, cipher));
        } finally {
            Arrays.fill(aesKey, (byte) 0);
        }
    }

    public String decrypt(String ciphertext) throws GeneralSecurityException {
        byte[] all = CryptoSupport.unb64(ciphertext);
        if (all.length < DATA_OFFSET + CryptoSupport.GCM_TAG_BYTES) {
            throw new IllegalArgumentException("Bản mã RSA + AES quá ngắn hoặc bị hỏng.");
        }
        byte[] wrappedKey = CryptoSupport.slice(all, 0, WRAPPED_KEY_BYTES);
        byte[] nonce = CryptoSupport.slice(all, WRAPPED_KEY_BYTES, DATA_OFFSET);
        byte[] cipher = CryptoSupport.slice(all, DATA_OFFSET, all.length);
        byte[] aesKey = rsa.decryptBytes(wrappedKey);
        try {
            return CryptoSupport.text(CryptoSupport.gcmDecrypt(aesKey, nonce, cipher));
        } finally {
            Arrays.fill(aesKey, (byte) 0);
        }
    }

    public String getPublicKeyBase64() {
        return rsa.getPublicKeyBase64();
    }

    public String getPrivateKeyBase64() {
        return rsa.getPrivateKeyBase64();
    }

    public void loadKeys(String publicB64, String privateB64) throws GeneralSecurityException {
        rsa.loadKeys(publicB64, privateB64, RSA_BITS);
    }
}
