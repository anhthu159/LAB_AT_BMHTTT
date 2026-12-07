package week_01;

import java.util.Locale;

/** Plaintext Autokey với khóa mồi và các chữ bản rõ được nối tiếp. */
public final class AutokeyCipher {
    private AutokeyCipher() {
    }

    public static String encrypt(String text, String key) {
        return transform(text, key, true);
    }

    public static String decrypt(String text, String key) {
        return transform(text, key, false);
    }

    private static String transform(String text, String key, boolean encrypt) {
        String seed = key.trim();
        if (!seed.matches("[A-Za-z]+")) {
            throw new IllegalArgumentException("Khóa Autokey chỉ gồm A-Z.");
        }
        int[] stream = seed.toUpperCase(Locale.ROOT).chars().map(letter -> letter - 'A').toArray();
        StringBuilder result = new StringBuilder(text.length());
        int next = 0;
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
            int input = character - base;
            int shift = stream[next];
            int output = Math.floorMod(input + (encrypt ? shift : -shift), 26);
            result.append((char) (base + output));
            stream[next] = encrypt ? input : output;
            next = (next + 1) % stream.length;
        }
        return result.toString();
    }
}
