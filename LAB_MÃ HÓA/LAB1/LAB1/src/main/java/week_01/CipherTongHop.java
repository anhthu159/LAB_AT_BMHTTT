package week_01;

public final class CipherTongHop {
    private CipherTongHop() {
    }

    public static String encrypt(String algorithm, String text, String key) {
        return transform(algorithm, text, key.trim(), true);
    }

    public static String decrypt(String algorithm, String text, String key) {
        return transform(algorithm, text, key.trim(), false);
    }

    public static String sampleKey(String algorithm) {
        return switch (algorithm) {
            case "Caesar", "Rail Fence" -> "3";
            case "Playfair" -> "KEYWORD";
            case "Transposition" -> "2,3,1";
            case "Vigenere", "Autokey" -> "KEY";
            default -> throw new IllegalArgumentException("Thuật toán không hỗ trợ: " + algorithm);
        };
    }

    private static String transform(String algorithm, String text, String key, boolean encrypt) {
        if (text.isEmpty()) {
            throw new IllegalArgumentException("Chưa nhập dữ liệu.");
        }
        return switch (algorithm) {
            case "Caesar" -> {
                int shift = parseInt(key, "Khóa Caesar phải là số nguyên, ví dụ 3.");
                yield encrypt ? CaesarCipher.encrypt(text, shift) : CaesarCipher.decrypt(text, shift);
            }
            case "Vigenere" -> encrypt ? VigenereCipher.encrypt(text, key) : VigenereCipher.decrypt(text, key);
            case "Rail Fence" -> {
                int rails = parseInt(key, "Số hàng Rail Fence phải là số nguyên, ví dụ 3.");
                yield encrypt ? RailFenceCipher.encrypt(text, rails) : RailFenceCipher.decrypt(text, rails);
            }
            case "Playfair" -> encrypt ? PlayfairCipher.encrypt(text, key) : PlayfairCipher.decrypt(text, key);
            case "Transposition" -> {
                int[] order = TranspositionCipher.parseKey(key);
                yield encrypt ? TranspositionCipher.encrypt(text, order) : TranspositionCipher.decrypt(text, order);
            }
            case "Autokey" -> encrypt ? AutokeyCipher.encrypt(text, key) : AutokeyCipher.decrypt(text, key);
            default -> throw new IllegalArgumentException("Thuật toán không hỗ trợ: " + algorithm);
        };
    }

    private static int parseInt(String key, String message) {
        try {
            return Integer.parseInt(key);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(message, ex);
        }
    }
}
