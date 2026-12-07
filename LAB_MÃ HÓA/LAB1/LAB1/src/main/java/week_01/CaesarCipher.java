package week_01;

/** Dịch vòng chữ cái A–Z và a–z, giữ nguyên mọi ký tự khác. */
public final class CaesarCipher {
    private CaesarCipher() {
    }

    public static String encrypt(String text, int key) {
        return transform(text, Math.floorMod(key, 26));
    }

    public static String decrypt(String text, int key) {
        return transform(text, (26 - Math.floorMod(key, 26)) % 26);
    }

    private static String transform(String text, int shift) {
        StringBuilder result = new StringBuilder(text.length());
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
            result.append((char) (base + (character - base + shift) % 26));
        }
        return result.toString();
    }
}
