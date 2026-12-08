package week_03;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;

/** RSA với OAEP dùng SHA-256 cho hàm băm và MGF1. */
public final class RSACipher {
    private RSAPublicKey publicKey;
    private RSAPrivateKey privateKey;

    public void generateKeys(int keyBits) throws GeneralSecurityException {
        checkBits(keyBits);
        KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
        generator.initialize(keyBits);
        KeyPair pair = generator.generateKeyPair();
        publicKey = (RSAPublicKey) pair.getPublic();
        privateKey = (RSAPrivateKey) pair.getPrivate();
    }

    public boolean hasKeys() {
        return publicKey != null && privateKey != null;
    }

    public int getBits() {
        return publicKey == null ? 0 : publicKey.getModulus().bitLength();
    }

    public int maxPlaintextBytes() {
        return publicKey == null ? 0 : getBits() / 8 - 2 * 32 - 2;
    }

    public String encrypt(String plaintext) throws GeneralSecurityException {
        return CryptoSupport.b64(encryptBytes(CryptoSupport.utf8(plaintext)));
    }

    public String decrypt(String ciphertext) throws GeneralSecurityException {
        return CryptoSupport.text(decryptBytes(CryptoSupport.unb64(ciphertext)));
    }

    byte[] encryptBytes(byte[] data) throws GeneralSecurityException {
        if (publicKey == null) {
            throw new IllegalStateException("Chưa có khóa: bấm Generate Keys hoặc Load Keys.");
        }
        int limit = maxPlaintextBytes();
        if (data.length > limit) {
            throw new IllegalArgumentException("Bản rõ " + data.length + " byte vượt giới hạn "
                    + limit + " byte của RSA-" + getBits() + ". Văn bản dài dùng RSA + AES.");
        }
        return CryptoSupport.rsaOaep(Cipher.ENCRYPT_MODE, publicKey).doFinal(data);
    }

    byte[] decryptBytes(byte[] data) throws GeneralSecurityException {
        if (privateKey == null) {
            throw new IllegalStateException("Chưa có khóa riêng.");
        }
        if (data.length != getBits() / 8) {
            throw new IllegalArgumentException("Độ dài bản mã RSA không hợp lệ.");
        }
        return CryptoSupport.rsaOaep(Cipher.DECRYPT_MODE, privateKey).doFinal(data);
    }

    public String getPublicKeyBase64() {
        return CryptoSupport.keyBase64(publicKey);
    }

    public String getPrivateKeyBase64() {
        return CryptoSupport.keyBase64(privateKey);
    }

    public void loadKeys(String publicB64, String privateB64) throws GeneralSecurityException {
        loadKeys(publicB64, privateB64, 0);
    }

    void loadKeys(String publicB64, String privateB64, int requiredBits) throws GeneralSecurityException {
        KeyFactory factory = KeyFactory.getInstance("RSA");
        RSAPublicKey loadedPublic = (RSAPublicKey) factory.generatePublic(
                new X509EncodedKeySpec(CryptoSupport.unb64(publicB64)));
        int loadedBits = loadedPublic.getModulus().bitLength();
        checkBits(loadedBits);
        if (requiredBits != 0 && loadedBits != requiredBits) {
            throw new InvalidKeyException("Cần khóa RSA-" + requiredBits + ".");
        }
        RSAPrivateKey loadedPrivate = privateB64.isBlank() ? null : (RSAPrivateKey) factory.generatePrivate(
                new PKCS8EncodedKeySpec(CryptoSupport.unb64(privateB64)));
        if (loadedPrivate != null && !loadedPublic.getModulus().equals(loadedPrivate.getModulus())) {
            throw new InvalidKeyException("Khóa công khai và khóa riêng RSA không cùng cặp.");
        }
        publicKey = loadedPublic;
        privateKey = loadedPrivate;
    }

    private static void checkBits(int keyBits) {
        if (keyBits != 2048 && keyBits != 3072) {
            throw new IllegalArgumentException("Chỉ chọn 2048 hoặc 3072 bit.");
        }
    }
}
