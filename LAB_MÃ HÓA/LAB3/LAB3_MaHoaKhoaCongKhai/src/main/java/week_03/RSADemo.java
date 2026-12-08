package week_03;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.Scanner;

/** Bài 3.1. Chạy Run File trong NetBeans hoặc truyền kích thước khóa và bản rõ. */
public final class RSADemo {
    private RSADemo() {
    }

    public static void main(String[] args) throws GeneralSecurityException {
        if (args.length != 0 && args.length != 2) {
            System.err.println("Cách chạy: week_03.RSADemo [2048|3072 \"bản rõ\"]");
            System.exit(2);
            return;
        }
        System.out.println("===== BÀI 3.1 - RSA (OAEP, SHA-256) =====");
        try (Scanner input = new Scanner(System.in, StandardCharsets.UTF_8)) {
            run(args, input);
        } catch (IllegalArgumentException ex) {
            System.err.println("Lỗi: " + ex.getMessage());
            System.exit(1);
        }
    }

    private static void run(String[] args, Scanner input) throws GeneralSecurityException {
        boolean interactive = args.length == 0;
        String selection = interactive ? read(input, "Nhập kích thước khóa (2048 hoặc 3072): ") : args[0];
        int bits = switch (selection.trim()) {
            case "2048" -> 2048;
            case "3072" -> 3072;
            default -> throw new IllegalArgumentException("Chỉ chọn 2048 hoặc 3072 bit.");
        };
        RSACipher rsa = new RSACipher();
        long start = System.nanoTime();
        rsa.generateKeys(bits);
        double elapsedMs = (System.nanoTime() - start) / 1_000_000.0;
        System.out.printf("Đã tạo cặp khóa RSA-%d trong %.0f ms%n", bits, elapsedMs);
        String publicKey = rsa.getPublicKeyBase64();
        System.out.printf("Khóa công khai (Base64, %d ký tự): %s...%n", publicKey.length(), publicKey.substring(0, 40));
        System.out.printf("Giới hạn bản rõ: %d byte%n", rsa.maxPlaintextBytes());

        String plain = interactive ? read(input, "Nhập bản rõ: ") : args[1];
        String cipher = rsa.encrypt(plain);
        String decrypted = rsa.decrypt(cipher);
        System.out.printf("Bản mã (Base64, %d ký tự): %s%n", cipher.length(), cipher);
        System.out.println("Giải mã: " + decrypted);
        System.out.println("Khôi phục đúng: " + plain.equals(decrypted));
    }

    private static String read(Scanner input, String prompt) {
        System.out.print(prompt);
        if (!input.hasNextLine()) {
            throw new IllegalArgumentException("Chưa nhập đủ dữ liệu.");
        }
        return input.nextLine();
    }
}
