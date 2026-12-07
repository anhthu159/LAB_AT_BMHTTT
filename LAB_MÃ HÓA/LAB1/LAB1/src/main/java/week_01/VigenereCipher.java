package week_01;

import java.util.Locale;

/** Mật mã Vigenère với khóa lặp và bảng chữ cái A–Z. */
public final class VigenereCipher {
    private VigenereCipher() {
    }

    public static String encrypt(String text, String key) {
        return transform(text, key, 1);
    }

    public static String decrypt(String text, String key) {
        return transform(text, key, -1);
    }

    private static String transform(String text, String key, int direction) {
        String letters = key.trim();
        if (!letters.matches("[A-Za-z]+")) {
            throw new IllegalArgumentException("Khóa Vigenere chỉ gồm A-Z.");
        }
        letters = letters.toUpperCase(Locale.ROOT);

        StringBuilder result = new StringBuilder(text.length());
        int keyIndex = 0;
        for (char character : text.toCharArray()) {
            char base;
            if (character >= 'A' && character <= 'Z') {
                base = 'A';
            } else if (character >= 'a' && character <= 'z') {
                base = 'a';
            } else {
                result.append(character);
                continue;
            }
            int shift = letters.charAt(keyIndex++ % letters.length()) - 'A';
            result.append((char) (base + Math.floorMod(character - base + direction * shift, 26)));
        }
        return result.toString();
    }
}
