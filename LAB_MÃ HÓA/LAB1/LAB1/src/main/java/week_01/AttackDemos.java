package week_01;

import java.util.Locale;

/** Phân tích mật mã cổ điển trên dữ liệu thực hành. */
public final class AttackDemos {
    private static final double[] ENGLISH_FREQUENCY = {
        8.2, 1.5, 2.8, 4.3, 12.7, 2.2, 2.0, 6.1, 7.0, 0.15, 0.77, 4.0, 2.4,
        6.7, 7.5, 1.9, 0.095, 6.0, 6.3, 9.1, 2.8, 0.98, 2.4, 0.15, 2.0, 0.074
    };

    private AttackDemos() {
    }

    public static String caesarBruteForce(String cipher) {
        if (cipher.chars().noneMatch(c -> letter(c) >= 0)) {
            throw new IllegalArgumentException("Bản mã Caesar cần ít nhất một chữ cái A-Z.");
        }
        String[] candidates = new String[26];
        int bestKey = 0;
        double bestScore = Double.NEGATIVE_INFINITY;
        for (int key = 0; key < candidates.length; key++) {
            String plain = CaesarCipher.decrypt(cipher, key);
            candidates[key] = plain;
            double score = englishScore(plain);
            if (score > bestScore) {
                bestKey = key;
                bestScore = score;
            }
        }

        StringBuilder result = new StringBuilder("k  | Bản rõ thử\n");
        for (int key = 0; key < candidates.length; key++) {
            result.append(String.format(Locale.ROOT, "%2d | %s%s%n", key, candidates[key],
                    key == bestKey ? "   <== điểm tần suất cao nhất" : ""));
        }
        return result.append("Kết luận: khóa k = ").append(bestKey)
                .append(", bản rõ = ").append(candidates[bestKey]).toString();
    }

    public static String frequency(String cipher) {
        int[] counts = new int[26];
        int total = 0;
        for (int i = 0; i < cipher.length(); i++) {
            int index = letter(cipher.charAt(i));
            if (index >= 0) {
                counts[index]++;
                total++;
            }
        }
        if (total == 0) {
            return "Bản mã không có chữ cái A-Z.";
        }

        StringBuilder table = new StringBuilder("Chữ | Số lần | Tần suất\n");
        for (int i = 0; i < counts.length; i++) {
            if (counts[i] > 0) {
                table.append(String.format(Locale.ROOT, " %c  | %6d | %5.1f %%\n",
                        'A' + i, counts[i], 100.0 * counts[i] / total));
            }
        }
        return table.append("Tổng số chữ: ").append(total).toString();
    }

    public static String knownPlaintext(String plain, String cipher) {
        String input = plain.trim();
        String output = cipher.trim();
        if (input.isEmpty() || input.length() != output.length()) {
            throw new IllegalArgumentException("Bản rõ và bản mã phải cùng độ dài.");
        }
        StringBuilder key = new StringBuilder(input.length());
        for (int i = 0; i < input.length(); i++) {
            int p = letter(input.charAt(i));
            int c = letter(output.charAt(i));
            if (p < 0 || c < 0) {
                throw new IllegalArgumentException("Chỉ nhập chữ A-Z, không dấu, không khoảng trắng.");
            }
            key.append((char) ('A' + Math.floorMod(c - p, 26)));
        }
        return key.toString();
    }

    private static double englishScore(String plain) {
        double result = 0;
        for (int i = 0; i < plain.length(); i++) {
            int index = letter(plain.charAt(i));
            if (index >= 0) {
                result += Math.log(ENGLISH_FREQUENCY[index]);
            }
        }
        return result;
    }

    private static int letter(int character) {
        if (character >= 'A' && character <= 'Z') {
            return character - 'A';
        }
        if (character >= 'a' && character <= 'z') {
            return character - 'a';
        }
        return -1;
    }
}
