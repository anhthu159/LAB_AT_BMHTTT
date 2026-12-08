package week_03;

import java.nio.file.Files;
import java.nio.file.Path;
import javax.crypto.AEADBadTagException;

/** Kiểm tra các ca bắt buộc của lớp mật mã bằng JDK, không cần JDBC. */
public final class CryptoChecks {
    private CryptoChecks() {
    }

    public static void main(String[] args) throws Exception {
        checkRsa(2048, 190, 344);
        checkRsa(3072, 318, 512);
        checkEcc();
        checkHybrid();
        checkSignature();
    }

    private static void checkRsa(int bits, int maxBytes, int cipherLength) throws Exception {
        RSACipher rsa = new RSACipher();
        expectFailure(IllegalStateException.class, () -> rsa.encrypt("HELLO RSA"));
        long start = System.nanoTime();
        rsa.generateKeys(bits);
        double elapsedMs = (System.nanoTime() - start) / 1_000_000.0;
        String first = rsa.encrypt("HELLO RSA");
        String second = rsa.encrypt("HELLO RSA");
        require("HELLO RSA".equals(rsa.decrypt(first)), "RSA: giải mã sai nội dung");
        require("HELLO RSA".equals(rsa.decrypt(second)), "RSA: giải mã lần hai sai nội dung");
        require(!first.equals(second), "RSA: OAEP phải tạo hai bản mã khác nhau");
        require(first.length() == cipherLength, "RSA: độ dài Base64 sai");
        require(rsa.maxPlaintextBytes() == maxBytes, "RSA: giới hạn OAEP sai");

        String boundary = "ế" + "x".repeat(maxBytes - 3);
        require(CryptoSupport.utf8(boundary).length == maxBytes, "RSA: dữ liệu biên thử nghiệm sai");
        require(boundary.equals(rsa.decrypt(rsa.encrypt(boundary))), "RSA: lỗi đúng tại giới hạn byte");
        expectFailure(IllegalArgumentException.class, () -> rsa.encrypt(boundary + "x"));
        expectFailure(IllegalArgumentException.class, () -> rsa.decrypt("khong-phai-base64!"));
        expectFailure(IllegalArgumentException.class, () -> rsa.decrypt("AA=="));
        System.out.printf("PASS RSA-%d | sinh khóa %.0f ms | Base64 %d ký tự | biên %d byte | vượt biên bị từ chối%n",
                bits, elapsedMs, first.length(), maxBytes);
    }

    private static void checkEcc() throws Exception {
        ECCCipher source = new ECCCipher();
        source.generateKeys();
        String ciphertext = source.encrypt("HELLO ECC");
        require("HELLO ECC".equals(source.decrypt(ciphertext)), "ECC: giải mã sai nội dung");
        String[] keys = saveAndReadKeys(source.getPublicKeyBase64(), source.getPrivateKeyBase64());
        ECCCipher reopened = new ECCCipher();
        reopened.loadKeys(keys[0], keys[1]);
        require("HELLO ECC".equals(reopened.decrypt(ciphertext)), "ECC: nạp lại khóa thất bại");
        reopened.generateKeys();
        expectFailure(AEADBadTagException.class, () -> reopened.decrypt(ciphertext));
        System.out.println("PASS ECC | HELLO ECC | đọc lại tệp khóa và giải mã bản mã cũ | khóa sai bị từ chối");
    }

    private static void checkHybrid() throws Exception {
        RSA_AES_Cipher source = new RSA_AES_Cipher();
        source.generateKeys();
        String plaintext = "Dòng kiểm thử hệ mã lai RSA và AES-GCM.\n".repeat(30);
        require(plaintext.length() > 1_000, "RSA + AES: dữ liệu thử phải dài hơn 1000 ký tự");
        String ciphertext = source.encrypt(plaintext);
        require(plaintext.equals(source.decrypt(ciphertext)), "RSA + AES: giải mã sai nội dung");
        String[] keys = saveAndReadKeys(source.getPublicKeyBase64(), source.getPrivateKeyBase64());
        RSA_AES_Cipher reopened = new RSA_AES_Cipher();
        reopened.loadKeys(keys[0], keys[1]);
        require(plaintext.equals(reopened.decrypt(ciphertext)), "RSA + AES: nạp lại khóa thất bại");

        int position = ciphertext.length() / 2;
        char replacement = ciphertext.charAt(position) == 'A' ? 'B' : 'A';
        String edited = ciphertext.substring(0, position) + replacement + ciphertext.substring(position + 1);
        expectFailure(AEADBadTagException.class, () -> reopened.decrypt(edited));
        System.out.printf("PASS RSA + AES | %d ký tự, %d byte UTF-8 | khôi phục đủ | bản mã bị sửa bị từ chối%n",
                plaintext.length(), CryptoSupport.utf8(plaintext).length);
    }

    private static void checkSignature() throws Exception {
        ECCSignature signer = new ECCSignature();
        signer.generateKeys();
        String message = "THONG DIEP A";
        String signature = signer.sign(message);
        require(signer.verify(message, signature), "ECDSA: chữ ký ban đầu phải VALID");
        require(!signer.verify("THONG DIEP B", signature), "ECDSA: thông điệp bị sửa phải INVALID");
        require(signer.verify(message, signature), "ECDSA: khôi phục thông điệp phải VALID");
        require(!signer.verify(message, "khong-phai-base64!"), "ECDSA: chữ ký sai định dạng phải INVALID");

        ECCSignature other = new ECCSignature();
        other.generateKeys();
        require(!other.verify(message, signature), "ECDSA: khóa công khai khác phải INVALID");

        String[] keys = CryptoSupport.fromKeyFile("PUBLIC=" + signer.getPublicKeyBase64());
        other.loadKeys(keys[0], keys[1]);
        require(other.verify(message, signature), "ECDSA: khóa công khai của người ký phải VALID");
        require(other.getPrivateKeyBase64().isEmpty(), "ECDSA: tệp PUBLIC không cung cấp khóa riêng");
        expectFailure(IllegalStateException.class, () -> other.sign(message));
        System.out.println("PASS ECDSA | A VALID | B INVALID | khôi phục A VALID | khóa khác INVALID | PUBLIC chỉ Verify");
    }

    private static String[] saveAndReadKeys(String publicKey, String privateKey) throws Exception {
        Path file = Files.createTempFile("lab3-test-key-", ".txt");
        try {
            Files.writeString(file, CryptoSupport.toKeyFile(publicKey, privateKey));
            return CryptoSupport.fromKeyFile(Files.readString(file));
        } finally {
            Files.deleteIfExists(file);
        }
    }

    private static void require(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static void expectFailure(Class<? extends Exception> type, CheckedAction action) throws Exception {
        try {
            action.run();
        } catch (Exception ex) {
            if (type.isInstance(ex)) {
                return;
            }
            throw ex;
        }
        throw new AssertionError("Cần từ chối dữ liệu bằng " + type.getSimpleName());
    }

    @FunctionalInterface
    private interface CheckedAction {
        void run() throws Exception;
    }
}
