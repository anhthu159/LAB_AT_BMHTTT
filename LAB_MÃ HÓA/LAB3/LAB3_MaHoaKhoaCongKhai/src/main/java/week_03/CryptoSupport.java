package week_03;

import java.nio.charset.StandardCharsets;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.interfaces.ECKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import javax.crypto.spec.SecretKeySpec;

/** Các thao tác dùng chung với khóa, bản mã và văn bản UTF-8. */
public final class CryptoSupport {
    static final int AES_KEY_BYTES = 32;
    static final int GCM_NONCE_BYTES = 12;
    static final int GCM_TAG_BYTES = 16;

    private static final SecureRandom RANDOM = new SecureRandom();
    private static final ECGenParameterSpec P256 = new ECGenParameterSpec("secp256r1");
    private static final OAEPParameterSpec OAEP = new OAEPParameterSpec(
            "SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT);

    private CryptoSupport() {
    }

    public static byte[] randomBytes(int length) {
        byte[] result = new byte[length];
        RANDOM.nextBytes(result);
        return result;
    }

    public static String b64(byte[] data) {
        return Base64.getEncoder().encodeToString(data);
    }

    public static byte[] unb64(String text) {
        try {
            return Base64.getDecoder().decode(text.replaceAll("\\s+", ""));
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException("Dữ liệu không phải Base64 hợp lệ.", ex);
        }
    }

    public static byte[] utf8(String text) {
        return text.getBytes(StandardCharsets.UTF_8);
    }

    public static String text(byte[] data) {
        return new String(data, StandardCharsets.UTF_8);
    }

    public static byte[] concat(byte[]... parts) {
        int length = 0;
        for (byte[] part : parts) {
            length = Math.addExact(length, part.length);
        }
        byte[] result = new byte[length];
        int position = 0;
        for (byte[] part : parts) {
            System.arraycopy(part, 0, result, position, part.length);
            position += part.length;
        }
        return result;
    }

    public static byte[] slice(byte[] data, int from, int to) {
        if (from < 0 || to > data.length || from > to) {
            throw new IllegalArgumentException("Bản mã quá ngắn hoặc bị hỏng.");
        }
        return Arrays.copyOfRange(data, from, to);
    }

    public static byte[] gcmEncrypt(byte[] key, byte[] nonce, byte[] plain)
            throws GeneralSecurityException {
        return gcm(Cipher.ENCRYPT_MODE, key, nonce).doFinal(plain);
    }

    public static byte[] gcmDecrypt(byte[] key, byte[] nonce, byte[] data)
            throws GeneralSecurityException {
        return gcm(Cipher.DECRYPT_MODE, key, nonce).doFinal(data);
    }

    private static Cipher gcm(int mode, byte[] key, byte[] nonce) throws GeneralSecurityException {
        if (key.length != AES_KEY_BYTES || nonce.length != GCM_NONCE_BYTES) {
            throw new IllegalArgumentException("AES-256-GCM cần khóa 32 byte và nonce 12 byte.");
        }
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(mode, new SecretKeySpec(key, "AES"), new GCMParameterSpec(GCM_TAG_BYTES * 8, nonce));
        return cipher;
    }

    /** HKDF-SHA256 theo RFC 5869. Một khối đầu ra đủ cho khóa AES-256. */
    public static byte[] hkdf(byte[] secret, byte[] salt, byte[] info) throws GeneralSecurityException {
        Mac mac = Mac.getInstance("HmacSHA256");
        byte[] extractSalt = salt.length == 0 ? new byte[mac.getMacLength()] : salt;
        mac.init(new SecretKeySpec(extractSalt, "HmacSHA256"));
        byte[] prk = mac.doFinal(secret);
        try {
            mac.init(new SecretKeySpec(prk, "HmacSHA256"));
            mac.update(info);
            mac.update((byte) 1);
            return mac.doFinal();
        } finally {
            Arrays.fill(prk, (byte) 0);
        }
    }

    public static String toKeyFile(String publicB64, String privateB64) {
        return "PUBLIC=" + publicB64.trim() + "\nPRIVATE=" + privateB64.trim() + "\n";
    }

    public static String[] fromKeyFile(String content) {
        String publicB64 = "";
        String privateB64 = "";
        for (String line : content.split("\\R")) {
            String field = line.strip().replaceFirst("^\\uFEFF", "");
            if (field.startsWith("PUBLIC=")) {
                publicB64 = field.substring("PUBLIC=".length()).trim();
            } else if (field.startsWith("PRIVATE=")) {
                privateB64 = field.substring("PRIVATE=".length()).trim();
            }
        }
        if (publicB64.isEmpty()) {
            throw new IllegalArgumentException("Tệp khóa phải có dòng PUBLIC=... có dữ liệu.");
        }
        return new String[]{publicB64, privateB64};
    }

    static KeyPair generateP256() throws GeneralSecurityException {
        KeyPairGenerator generator = KeyPairGenerator.getInstance("EC");
        generator.initialize(P256);
        return generator.generateKeyPair();
    }

    static PublicKey readP256Public(byte[] encoded) throws GeneralSecurityException {
        PublicKey key = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(encoded));
        checkP256((ECKey) key);
        return key;
    }

    static PrivateKey readP256Private(byte[] encoded) throws GeneralSecurityException {
        PrivateKey key = KeyFactory.getInstance("EC").generatePrivate(new PKCS8EncodedKeySpec(encoded));
        checkP256((ECKey) key);
        return key;
    }

    private static void checkP256(ECKey key) throws GeneralSecurityException {
        AlgorithmParameters parameters = AlgorithmParameters.getInstance("EC");
        parameters.init(P256);
        ECParameterSpec expected = parameters.getParameterSpec(ECParameterSpec.class);
        ECParameterSpec actual = key.getParams();
        if (!expected.getCurve().equals(actual.getCurve())
                || !expected.getGenerator().equals(actual.getGenerator())
                || !expected.getOrder().equals(actual.getOrder())
                || expected.getCofactor() != actual.getCofactor()) {
            throw new InvalidKeyException("Cần khóa EC trên đường cong secp256r1.");
        }
    }

    static Cipher rsaOaep(int mode, Key key) throws GeneralSecurityException {
        Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
        cipher.init(mode, key, OAEP);
        return cipher;
    }

    static String keyBase64(Key key) {
        return key == null ? "" : b64(key.getEncoded());
    }
}
