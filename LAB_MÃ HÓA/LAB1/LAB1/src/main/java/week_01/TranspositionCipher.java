package week_01;

/** Hoán vị cột theo thứ tự đọc được liệt kê trong khóa. */
public final class TranspositionCipher {
    private TranspositionCipher() {
    }

    public static String encrypt(String text, int[] key) {
        return transform(text, key, true);
    }

    public static String decrypt(String text, int[] key) {
        return transform(text, key, false);
    }

    public static int[] parseKey(String text) {
        String[] fields = text.trim().split("\\s*,\\s*", -1);
        int[] key = new int[fields.length];
        try {
            for (int i = 0; i < fields.length; i++) {
                key[i] = Integer.parseInt(fields[i]);
            }
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(
                    "Khóa phải là các số cách nhau bởi dấu phẩy, ví dụ 2,3,1.", ex);
        }
        validateKey(key);
        return key;
    }

    private static void validateKey(int[] key) {
        if (key == null || key.length < 2 || key.length > 50) {
            throw new IllegalArgumentException("Khóa phải có từ 2 đến 50 cột.");
        }
        boolean[] used = new boolean[key.length + 1];
        for (int column : key) {
            if (column < 1 || column > key.length || used[column]) {
                throw new IllegalArgumentException("Khóa phải là hoán vị 1..m.");
            }
            used[column] = true;
        }
    }

    private static String transform(String text, int[] key, boolean encrypt) {
        validateKey(key);
        int[] input = text.codePoints().toArray();
        int[] output = new int[input.length];
        int offset = 0;
        for (int column : key) {
            for (long position = column - 1; position < input.length; position += key.length) {
                int index = (int) position;
                if (encrypt) {
                    output[offset] = input[index];
                } else {
                    output[index] = input[offset];
                }
                offset++;
            }
        }
        return new String(output, 0, output.length);
    }
}
