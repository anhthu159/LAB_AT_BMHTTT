package week_03;

import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Arrays;
import javax.crypto.KeyAgreement;

/** ECIES của LAB 3 với ECDH P-256, HKDF-SHA256 và AES-256-GCM. */
public final class ECCCipher {
    private static final byte[] INFO = CryptoSupport.utf8("LAB3-ECC-AESGCM");
    private static final int EPHEMERAL_BYTES = 91;
    private static final int SALT_BYTES = 16;
    private static final int NONCE_OFFSET = EPHEMERAL_BYTES + SALT_BYTES;
    private static final int DATA_OFFSET = NONCE_OFFSET + CryptoSupport.GCM_NONCE_BYTES;

    private PublicKey publicKey;
    private PrivateKey privateKey;

    public void generateKeys() throws GeneralSecurityException {
        KeyPair pair = CryptoSupport.generateP256();
        publicKey = pair.getPublic();
        privateKey = pair.getPrivate();
    }

    public String encrypt(String plaintext) throws GeneralSecurityException {
        if (publicKey == null) {
            throw new IllegalStateException("Chưa có khóa: bấm Generate Keys hoặc Load Keys.");
        }
        KeyPair ephemeral = CryptoSupport.generateP256();
        byte[] publicBytes = ephemeral.getPublic().getEncoded();
        if (publicBytes.length != EPHEMERAL_BYTES) {
            throw new GeneralSecurityException("Khóa công khai tạm phải ở dạng X.509 P-256 91 byte.");
        }
        byte[] salt = CryptoSupport.randomBytes(SALT_BYTES);
        byte[] nonce = CryptoSupport.randomBytes(CryptoSupport.GCM_NONCE_BYTES);
        byte[] aesKey = deriveKey(ephemeral.getPrivate(), publicKey, salt);
        try {
            byte[] cipher = CryptoSupport.gcmEncrypt(aesKey, nonce, CryptoSupport.utf8(plaintext));
            return CryptoSupport.b64(CryptoSupport.concat(publicBytes, salt, nonce, cipher));
        } finally {
            Arrays.fill(aesKey, (byte) 0);
        }
    }

    public String decrypt(String ciphertext) throws GeneralSecurityException {
        if (privateKey == null) {
            throw new IllegalStateException("Chưa có khóa riêng.");
        }
        byte[] all = CryptoSupport.unb64(ciphertext);
        if (all.length < DATA_OFFSET + CryptoSupport.GCM_TAG_BYTES) {
            throw new IllegalArgumentException("Bản mã ECC quá ngắn hoặc bị hỏng.");
        }
        PublicKey ephemeral = CryptoSupport.readP256Public(CryptoSupport.slice(all, 0, EPHEMERAL_BYTES));
        byte[] salt = CryptoSupport.slice(all, EPHEMERAL_BYTES, NONCE_OFFSET);
        byte[] nonce = CryptoSupport.slice(all, NONCE_OFFSET, DATA_OFFSET);
        byte[] cipher = CryptoSupport.slice(all, DATA_OFFSET, all.length);
        byte[] aesKey = deriveKey(privateKey, ephemeral, salt);
        try {
            return CryptoSupport.text(CryptoSupport.gcmDecrypt(aesKey, nonce, cipher));
        } finally {
            Arrays.fill(aesKey, (byte) 0);
        }
    }

    private static byte[] deriveKey(PrivateKey own, PublicKey peer, byte[] salt)
            throws GeneralSecurityException {
        KeyAgreement agreement = KeyAgreement.getInstance("ECDH");
        agreement.init(own);
        agreement.doPhase(peer, true);
        byte[] sharedSecret = agreement.generateSecret();
        try {
            return CryptoSupport.hkdf(sharedSecret, salt, INFO);
        } finally {
            Arrays.fill(sharedSecret, (byte) 0);
        }
    }

    public String getPublicKeyBase64() {
        return CryptoSupport.keyBase64(publicKey);
    }

    public String getPrivateKeyBase64() {
        return CryptoSupport.keyBase64(privateKey);
    }

    public void loadKeys(String publicB64, String privateB64) throws GeneralSecurityException {
        PublicKey loadedPublic = CryptoSupport.readP256Public(CryptoSupport.unb64(publicB64));
        PrivateKey loadedPrivate = privateB64.isBlank() ? null
                : CryptoSupport.readP256Private(CryptoSupport.unb64(privateB64));
        publicKey = loadedPublic;
        privateKey = loadedPrivate;
    }
}
