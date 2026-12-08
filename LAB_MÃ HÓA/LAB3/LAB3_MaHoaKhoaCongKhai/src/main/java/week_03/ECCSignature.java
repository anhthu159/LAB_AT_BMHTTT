package week_03;

import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;

/** Chữ ký SHA256withECDSA trên secp256r1. */
public final class ECCSignature {
    private PublicKey publicKey;
    private PrivateKey privateKey;

    public void generateKeys() throws GeneralSecurityException {
        KeyPair pair = CryptoSupport.generateP256();
        publicKey = pair.getPublic();
        privateKey = pair.getPrivate();
    }

    public String sign(String message) throws GeneralSecurityException {
        if (privateKey == null) {
            throw new IllegalStateException("Chưa có khóa riêng: bấm Generate Keys hoặc Load Keys.");
        }
        Signature signature = Signature.getInstance("SHA256withECDSA");
        signature.initSign(privateKey);
        signature.update(CryptoSupport.utf8(message));
        return CryptoSupport.b64(signature.sign());
    }

    public boolean verify(String message, String signatureB64) throws GeneralSecurityException {
        if (publicKey == null) {
            throw new IllegalStateException("Chưa có khóa công khai.");
        }
        Signature signature = Signature.getInstance("SHA256withECDSA");
        signature.initVerify(publicKey);
        signature.update(CryptoSupport.utf8(message));
        try {
            return signature.verify(CryptoSupport.unb64(signatureB64));
        } catch (IllegalArgumentException | SignatureException ex) {
            return false;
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
