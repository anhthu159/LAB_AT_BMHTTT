package week_01;

/** Mật mã hàng rào zíc-zắc trên các điểm mã Unicode. */
public final class RailFenceCipher {
    private RailFenceCipher() {
    }

    public static String encrypt(String text, int rails) {
        return transform(text, rails, true);
    }

    public static String decrypt(String text, int rails) {
        return transform(text, rails, false);
    }

    private static String transform(String text, int rails, boolean encrypt) {
        if (rails < 2 || rails > 1000) {
            throw new IllegalArgumentException("Số hàng phải từ 2 đến 1000.");
        }
        int[] input = text.codePoints().toArray();
        if (rails >= input.length) {
            return text;
        }

        int[] offsets = new int[rails];
        for (int i = 0; i < input.length; i++) {
            offsets[rowAt(i, rails)]++;
        }
        int nextStart = 0;
        for (int row = 0; row < rails; row++) {
            int rowLength = offsets[row];
            offsets[row] = nextStart;
            nextStart += rowLength;
        }

        int[] output = new int[input.length];
        for (int i = 0; i < input.length; i++) {
            int offset = offsets[rowAt(i, rails)]++;
            if (encrypt) {
                output[offset] = input[i];
            } else {
                output[i] = input[offset];
            }
        }
        return new String(output, 0, output.length);
    }

    private static int rowAt(int index, int rails) {
        int cycle = 2 * (rails - 1);
        int position = index % cycle;
        return Math.min(position, cycle - position);
    }
}
