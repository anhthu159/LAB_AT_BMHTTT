package week_02;

final class CipherTextFile {
    private CipherTextFile() {
    }

    static String format(String field, String value, String ciphertext) {
        return field + "=" + value.strip() + "\n" + ciphertext.strip() + "\n";
    }

    static String[] parse(String field, String content) {
        String prefix = field + "=";
        String[] lines = content.strip().split("\\R", -1);
        if (lines.length != 2 || !lines[0].startsWith(prefix) || lines[1].isBlank()) {
            throw new IllegalArgumentException("Tệp cần đúng hai dòng: " + prefix + "... và bản mã.");
        }
        return new String[] {lines[0].substring(prefix.length()).strip(), lines[1].strip()};
    }
}
