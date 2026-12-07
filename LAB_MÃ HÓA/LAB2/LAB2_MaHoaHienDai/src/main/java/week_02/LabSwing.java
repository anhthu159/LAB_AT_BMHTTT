package week_02;

import java.awt.EventQueue;
import java.util.function.Supplier;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

final class LabSwing {
    @FunctionalInterface
    interface Transform {
        String run(String text) throws Exception;
    }

    private LabSwing() {
    }

    static void launch(Supplier<? extends JFrame> form) {
        EventQueue.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
            } catch (ReflectiveOperationException | UnsupportedLookAndFeelException ignored) {
                // Dùng giao diện mặc định nếu môi trường thiếu Nimbus.
            }
            form.get().setVisible(true);
        });
    }

    static void error(JFrame form, String title, String message) {
        JOptionPane.showMessageDialog(form, message, title, JOptionPane.ERROR_MESSAGE);
    }

    static void status(JLabel label, String message) {
        String escaped = message.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
        label.setText("<html>" + escaped + "</html>");
    }

    static void crypt(JFrame form, JLabel status, String algorithm, boolean encrypt, String user,
            JTextArea source, JTextArea target, Transform transform) {
        String input = source.getText();
        if (encrypt ? input.isEmpty() : input.isBlank()) {
            error(form, "Thiếu dữ liệu", encrypt ? "Hãy nhập Plaintext." : "Hãy nhập Ciphertext.");
            return;
        }
        try {
            String result = transform.run(input);
            target.setText(result);
            target.setCaretPosition(0);
            String history = HistoryDao.tryInsert(algorithm, encrypt ? "ENCRYPT" : "DECRYPT",
                    user, input.length(), result.length());
            String detail = "";
            if (encrypt && algorithm.equals("AES-CTR")) {
                detail = " UTF-8 / bản mã thô: " + CipherUtil.utf8(input).length
                        + " / " + CipherUtil.fromB64(result).length + " byte.";
            }
            status(status, (encrypt ? "Đã mã hóa " : "Đã giải mã ") + algorithm + "." + detail + " " + history);
        } catch (IllegalArgumentException ex) {
            error(form, "Dữ liệu không hợp lệ", ex.getMessage());
        } catch (Exception ex) {
            error(form, encrypt ? "Mã hóa thất bại" : "Giải mã thất bại",
                    encrypt ? ex.getMessage() : "Giải mã thất bại: sai Key, sai IV hoặc bản mã bị hỏng.");
        }
    }

    static void save(JFrame form, JLabel status, JTextArea ciphertext, String filename) {
        save(form, status, ciphertext, filename, ciphertext::getText);
    }

    static void save(JFrame form, JLabel status, JTextArea ciphertext, String filename, Supplier<String> content) {
        if (ciphertext.getText().isBlank()) {
            error(form, "Chưa có dữ liệu", "Chưa có bản mã để lưu.");
            return;
        }
        try {
            String path = FileTextIO.saveString(form, content.get(), filename);
            if (path != null) {
                status(status, "Đã lưu tệp: " + path);
            }
        } catch (IllegalArgumentException ex) {
            error(form, "Dữ liệu không hợp lệ", ex.getMessage());
        }
    }

    static void open(JFrame form, JLabel status, JTextArea ciphertext) {
        String path = FileTextIO.openText(form, ciphertext);
        if (path != null) {
            ciphertext.setCaretPosition(0);
            status(status, "Đã mở tệp: " + path);
        }
    }

    static void open(JFrame form, JLabel status, JTextArea ciphertext, JTextField parameter,
            java.util.function.Function<String, String[]> parse) {
        String content = FileTextIO.openString(form);
        if (content == null) {
            return;
        }
        try {
            String[] parts = parse.apply(content);
            parameter.setText(parts[0]);
            ciphertext.setText(parts[1]);
            ciphertext.setCaretPosition(0);
            status(status, "Đã mở tệp. Nhập đúng Key rồi bấm Decrypt.");
        } catch (IllegalArgumentException ex) {
            error(form, "Tệp không hợp lệ", ex.getMessage());
        }
    }
}
