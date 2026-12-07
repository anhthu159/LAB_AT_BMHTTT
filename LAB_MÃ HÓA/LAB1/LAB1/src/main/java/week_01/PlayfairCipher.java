package week_01;

import java.util.Locale;

/** Playfair 5×5, dùng chung ô I/J và dùng X hoặc Q làm chữ đệm. */
public final class PlayfairCipher {
    private static final int SIDE = 5;
    private static final String ALPHABET = "ABCDEFGHIKLMNOPQRSTUVWXYZ";

    private final String matrix;
    private final int[] positions = new int[26];

    public PlayfairCipher(String key) {
        String letters = key.trim();
        if (!letters.matches("[A-Za-z]+")) {
            throw new IllegalArgumentException("Khóa Playfair chỉ gồm A-Z.");
        }
        String candidates = letters.toUpperCase(Locale.ROOT).replace('J', 'I') + ALPHABET;
        StringBuilder unique = new StringBuilder(SIDE * SIDE);
        boolean[] seen = new boolean[26];
        for (char letter : candidates.toCharArray()) {
            int index = letter - 'A';
            if (!seen[index]) {
                seen[index] = true;
                positions[index] = unique.length();
                unique.append(letter);
            }
        }
        matrix = unique.toString();
    }

    public static String encrypt(String text, String key) {
        return new PlayfairCipher(key).encrypt(text);
    }

    public static String decrypt(String text, String key) {
        return new PlayfairCipher(key).decrypt(text);
    }

    public static String getKeyMatrix(String key) {
        String alphabet = new PlayfairCipher(key).matrix;
        StringBuilder display = new StringBuilder();
        for (int i = 0; i < alphabet.length(); i++) {
            if (i > 0) {
                display.append(i % SIDE == 0 ? '\n' : ' ');
            }
            display.append(alphabet.charAt(i));
        }
        return display.toString();
    }

    public String encrypt(String text) {
        return transform(makePairs(normalize(text)), 1);
    }

    public String decrypt(String text) {
        String cipher = normalize(text);
        if (cipher.length() % 2 != 0) {
            throw new IllegalArgumentException("Bản mã Playfair phải có độ dài chẵn.");
        }
        return transform(cipher, SIDE - 1);
    }

    private static String normalize(String text) {
        String clean = text.toUpperCase(Locale.ROOT).replaceAll("[^A-Z]", "").replace('J', 'I');
        if (clean.isEmpty()) {
            throw new IllegalArgumentException("Văn bản Playfair cần chữ A-Z.");
        }
        return clean;
    }

    private static String makePairs(String text) {
        StringBuilder pairs = new StringBuilder();
        int index = 0;
        while (index < text.length()) {
            char first = text.charAt(index++);
            char second;
            if (index == text.length() || text.charAt(index) == first) {
                second = first == 'X' ? 'Q' : 'X';
            } else {
                second = text.charAt(index++);
            }
            pairs.append(first).append(second);
        }
        return pairs.toString();
    }

    private String transform(String pairs, int step) {
        StringBuilder result = new StringBuilder(pairs.length());
        for (int i = 0; i < pairs.length(); i += 2) {
            int a = positions[pairs.charAt(i) - 'A'];
            int b = positions[pairs.charAt(i + 1) - 'A'];
            int rowA = a / SIDE;
            int colA = a % SIDE;
            int rowB = b / SIDE;
            int colB = b % SIDE;
            if (rowA == rowB) {
                result.append(at(rowA, (colA + step) % SIDE));
                result.append(at(rowB, (colB + step) % SIDE));
            } else if (colA == colB) {
                result.append(at((rowA + step) % SIDE, colA));
                result.append(at((rowB + step) % SIDE, colB));
            } else {
                result.append(at(rowA, colB));
                result.append(at(rowB, colA));
            }
        }
        return result.toString();
    }

    private char at(int row, int column) {
        return matrix.charAt(row * SIDE + column);
    }
}
