package week_02;

/** RC4 được dùng để đối chiếu vector kiểm thử trong bài thực hành. */
public final class RC4Cipher {
    private RC4Cipher() {
    }

    public static byte[] apply(byte[] data, byte[] key) {
        if (key.length == 0 || key.length > 256) {
            throw new IllegalArgumentException("Khóa RC4 phải từ 1 đến 256 byte.");
        }
        int[] state = new int[256];
        for (int i = 0; i < state.length; i++) {
            state[i] = i;
        }

        // KSA: khởi tạo hoán vị từ khóa.
        int j = 0;
        for (int i = 0; i < state.length; i++) {
            j = (j + state[i] + Byte.toUnsignedInt(key[i % key.length])) & 255;
            swap(state, i, j);
        }

        // PRGA: XOR từng byte dữ liệu với dòng khóa.
        int i = 0;
        j = 0;
        byte[] output = new byte[data.length];
        for (int offset = 0; offset < data.length; offset++) {
            i = (i + 1) & 255;
            j = (j + state[i]) & 255;
            swap(state, i, j);
            output[offset] = (byte) (data[offset] ^ state[(state[i] + state[j]) & 255]);
        }
        return output;
    }

    private static void swap(int[] state, int i, int j) {
        int previous = state[i];
        state[i] = state[j];
        state[j] = previous;
    }

    public static String encrypt(String plaintext, String key) {
        CipherUtil.requireKey(key);
        return CipherUtil.hex(apply(CipherUtil.utf8(plaintext), CipherUtil.utf8(key)));
    }

    public static String decrypt(String ciphertext, String key) {
        CipherUtil.requireKey(key);
        return CipherUtil.text(apply(CipherUtil.fromHex(ciphertext), CipherUtil.utf8(key)));
    }
}
