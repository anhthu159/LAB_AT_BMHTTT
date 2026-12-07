package week_02;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;

/** Các ca kiểm thử độc lập SQL theo Bảng 2.1, chạy bằng main sau mvn package. */
public final class Lab2Checks {
    private static final String VIETNAMESE = "Xin chào Lab 2 - Mã hóa hiện đại!";
    private static final String LONG_TEXT = "Văn bản dài tiếng Việt có dấu. ".repeat(200);

    @FunctionalInterface
    private interface Check {
        void run() throws Exception;
    }

    private Lab2Checks() {
    }

    public static void main(String[] args) throws Exception {
        des();
        tripleDes();
        fileIo();
        aes();
        rc4();
        twofish();
        ctr();
    }

    private static void des() throws Exception {
        String key = "12345678";
        String first = DESCipher.encrypt(VIETNAMESE, key);
        String next = DESCipher.encrypt(VIETNAMESE, key);
        equal(VIETNAMESE, DESCipher.decrypt(first, key));
        differentIv(first, next);
        rejects(IllegalArgumentException.class, () -> DESCipher.encrypt(VIETNAMESE, "1234567"));
        rejects(IllegalArgumentException.class, () -> DESCipher.encrypt(VIETNAMESE, "1234567à"));
        rejects(Exception.class, () -> DESCipher.decrypt(first, "87654321"));
        System.out.println("PASS DES: UTF-8, IV mới 8 byte, key 7/9 byte và sai key 8 byte.");
    }

    private static void tripleDes() throws Exception {
        String key = "123456789012345678901234";
        String first = TripleDESCipher.encrypt(VIETNAMESE, key);
        String next = TripleDESCipher.encrypt(VIETNAMESE, key);
        equal(VIETNAMESE, TripleDESCipher.decrypt(first, key));
        differentIv(first, next);
        rejects(IllegalArgumentException.class, () -> TripleDESCipher.encrypt(VIETNAMESE, key.substring(1)));
        rejects(Exception.class, () -> TripleDESCipher.decrypt(first, "abcdefghijklmnopqrstuvwx"));
        System.out.println("PASS TripleDES: UTF-8, IV mới 8 byte, key 23 byte và sai key 24 byte.");
    }

    private static void differentIv(String first, String second) {
        byte[] a = Arrays.copyOf(CipherUtil.fromB64(first), 8);
        byte[] b = Arrays.copyOf(CipherUtil.fromB64(second), 8);
        if (Arrays.equals(a, b)) {
            throw new AssertionError("Hai lần mã hóa dùng cùng IV.");
        }
    }

    private static void fileIo() throws Exception {
        Path file = Files.createTempFile("lab2-utf8-", ".txt");
        try {
            FileTextIO.write(file, VIETNAMESE + "\n" + LONG_TEXT);
            equal(VIETNAMESE + "\n" + LONG_TEXT, FileTextIO.read(file));
            String des = DESCipher.encrypt(VIETNAMESE, "12345678");
            FileTextIO.write(file, des);
            equal(VIETNAMESE, DESCipher.decrypt(FileTextIO.read(file), "12345678"));
            String triple = TripleDESCipher.encrypt(VIETNAMESE, "123456789012345678901234");
            FileTextIO.write(file, triple);
            equal(VIETNAMESE, TripleDESCipher.decrypt(FileTextIO.read(file), "123456789012345678901234"));
        } finally {
            Files.deleteIfExists(file);
        }
        System.out.println("PASS FileTextIO: đọc/ghi UTF-8 và giải mã bản mã DES/TripleDES đọc lại.");
    }

    private static void aes() throws Exception {
        String key = "MatKhauAES@2026";
        String ciphertext = AESCipher.encrypt(VIETNAMESE, key);
        equal(VIETNAMESE, AESCipher.decrypt(ciphertext, key));
        byte[] raw = CipherUtil.fromB64(ciphertext);
        equal(16 + 12 + 16 + CipherUtil.utf8(VIETNAMESE).length, raw.length);
        rejects(AEADBadTagException.class, () -> AESCipher.decrypt(ciphertext, "key-khong-dung"));
        raw[raw.length - 17] ^= 1;
        rejects(AEADBadTagException.class, () -> AESCipher.decrypt(CipherUtil.b64(raw), key));
        rejects(IllegalArgumentException.class, () -> AESCipher.decrypt("AAAA", key));
        if (!UserDao.newTicket().matches("[A-F0-9]{32}")) {
            throw new AssertionError("Ticket phải có 32 ký tự HEX.");
        }
        System.out.println("PASS AES-GCM (lớp mã hóa): UTF-8, sai khóa và sửa bản mã bị từ chối, Ticket 32 HEX.");
    }

    private static void rc4() throws Exception {
        String ciphertext = RC4Cipher.encrypt("Plaintext", "Key");
        equal("BBF316E8D940AF0AD3", ciphertext);
        equal("Plaintext", RC4Cipher.decrypt(ciphertext, "Key"));
        equal(VIETNAMESE, RC4Cipher.decrypt(RC4Cipher.encrypt(VIETNAMESE, "Key"), "Key"));
        rejects(IllegalArgumentException.class, () -> RC4Cipher.decrypt("BBF", "Key"));
        rejects(IllegalArgumentException.class, () -> RC4Cipher.decrypt("BBG0", "Key"));
        rejects(IllegalArgumentException.class, () -> RC4Cipher.encrypt("Plaintext", ""));
        byte[] wrong = RC4Cipher.apply(CipherUtil.fromHex(ciphertext), CipherUtil.utf8("Bad"));
        if (Arrays.equals(CipherUtil.utf8("Plaintext"), wrong)) {
            throw new AssertionError("Khóa sai khôi phục cùng dữ liệu.");
        }
        System.out.println("PASS RC4: " + ciphertext + ", UTF-8, sai khóa cho byte khác, từ chối HEX lỗi.");
    }

    private static void twofish() throws Exception {
        String key = "Twofish@Lab2";
        String iv = TwofishCipher.newIv();
        equal(16, CipherUtil.fromHex(iv).length);
        String ciphertext = TwofishCipher.encrypt(VIETNAMESE, key, iv);
        Path path = Files.createTempFile("lab2-twofish-", ".txt");
        try {
            FileTextIO.write(path, TwofishCipher.toFile(iv, ciphertext));
            String[] restored = TwofishCipher.fromFile(FileTextIO.read(path));
            equal(iv, restored[0]);
            equal(ciphertext, restored[1]);
            equal(VIETNAMESE, TwofishCipher.decrypt(restored[1], key, restored[0]));
        } finally {
            Files.deleteIfExists(path);
        }
        String fixedIv = "000102030405060708090A0B0C0D0E0F";
        String fixedCiphertext = TwofishCipher.encrypt(VIETNAMESE, key, fixedIv);
        rejects(Exception.class, () -> TwofishCipher.decrypt(fixedCiphertext, "sai-khoa", fixedIv));
        rejects(IllegalArgumentException.class, () -> TwofishCipher.decrypt("AAAA", key, iv));
        rejects(IllegalArgumentException.class, () -> TwofishCipher.encrypt(VIETNAMESE, key, "AB"));
        rejects(IllegalArgumentException.class, () -> TwofishCipher.fromFile("IV=AB\n@@@"));
        System.out.println("PASS Twofish: IV 16 byte, tệp khôi phục IV và bản mã, sai khóa, IV và tệp lỗi.");
    }

    private static void ctr() throws Exception {
        String key = AESCTRCipher.newKey();
        String nonce = AESCTRCipher.newNonce();
        equal(32, CipherUtil.fromB64(key).length);
        equal(12, CipherUtil.fromB64(nonce).length);
        String encrypted = AESCTRCipher.encrypt(LONG_TEXT, key, nonce);
        int bytes = CipherUtil.utf8(LONG_TEXT).length;
        equal(bytes, CipherUtil.fromB64(encrypted).length);
        Path path = Files.createTempFile("lab2-ctr-", ".txt");
        try {
            FileTextIO.write(path, AESCTRCipher.toFile(nonce, encrypted));
            String[] restored = AESCTRCipher.fromFile(FileTextIO.read(path));
            equal(nonce, restored[0]);
            equal(encrypted, restored[1]);
            equal(LONG_TEXT, AESCTRCipher.decrypt(restored[1], key, restored[0]));
        } finally {
            Files.deleteIfExists(path);
        }
        rejects(IllegalArgumentException.class, () -> AESCTRCipher.encrypt(LONG_TEXT, "AAAA", nonce));
        rejects(IllegalArgumentException.class, () -> AESCTRCipher.encrypt(LONG_TEXT, key, "AAAA"));
        System.out.println("PASS AES-CTR: " + LONG_TEXT.length() + " ký tự, " + bytes
                + " byte vào = " + bytes + " byte bản mã thô; tệp, key và nonce.");
    }

    private static void equal(Object expected, Object actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("Mong đợi " + expected + " nhưng nhận " + actual);
        }
    }

    private static void rejects(Class<? extends Exception> expected, Check check) throws Exception {
        try {
            check.run();
        } catch (Exception ex) {
            if (expected.isInstance(ex)) {
                return;
            }
            throw ex;
        }
        throw new AssertionError("Ca dữ liệu sai phải phát sinh " + expected.getSimpleName());
    }
}
