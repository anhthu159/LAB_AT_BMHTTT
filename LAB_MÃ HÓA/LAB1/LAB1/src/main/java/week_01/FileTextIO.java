package week_01;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Locale;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.filechooser.FileNameExtensionFilter;

/** Các hộp thoại mở và lưu văn bản UTF-8 dùng chung cho các form. */
public final class FileTextIO {
    private FileTextIO() {
    }

    public static String openText(JFrame parent, JTextArea target) {
        return openText(parent, target, true);
    }

    public static String openText(JFrame parent, JTextArea target, boolean trim) {
        File file = chooseInput(parent);
        if (file == null) {
            return null;
        }
        String content = read(parent, file);
        if (content == null) {
            return null;
        }
        target.setText(trim ? content.trim() : content);
        return file.getAbsolutePath();
    }

    public static String openString(JFrame parent) {
        File file = chooseInput(parent);
        return file == null ? null : read(parent, file);
    }

    public static String saveText(JFrame parent, JTextArea source, String defaultName) {
        String content = source.getText();
        if (content.isBlank()) {
            JOptionPane.showMessageDialog(parent, "Chưa có nội dung để lưu.");
            return null;
        }
        return saveString(parent, content, defaultName);
    }

    public static String saveString(JFrame parent, String content, String defaultName) {
        JFileChooser chooser = textChooser();
        chooser.setSelectedFile(new File(defaultName));
        if (chooser.showSaveDialog(parent) != JFileChooser.APPROVE_OPTION) {
            return null;
        }
        File file = chooser.getSelectedFile();
        if (!file.getName().toLowerCase(Locale.ROOT).endsWith(".txt")) {
            file = new File(file.getParentFile(), file.getName() + ".txt");
        }
        if (file.isFile() && JOptionPane.showConfirmDialog(parent,
                "Tệp đã tồn tại. Bạn có muốn ghi đè?", "Xác nhận ghi đè",
                JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
            return null;
        }
        try {
            Files.writeString(file.toPath(), content, StandardCharsets.UTF_8);
            return file.getAbsolutePath();
        } catch (IOException | SecurityException ex) {
            JOptionPane.showMessageDialog(parent, "Không lưu được tệp: " + ex.getMessage(),
                    "Lỗi lưu tệp", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    private static JFileChooser textChooser() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("Text file (*.txt)", "txt"));
        return chooser;
    }

    private static File chooseInput(JFrame parent) {
        JFileChooser chooser = textChooser();
        return chooser.showOpenDialog(parent) == JFileChooser.APPROVE_OPTION
                ? chooser.getSelectedFile() : null;
    }

    private static String read(JFrame parent, File file) {
        try {
            return Files.readString(file.toPath(), StandardCharsets.UTF_8);
        } catch (IOException | SecurityException ex) {
            JOptionPane.showMessageDialog(parent, "Không đọc được tệp: " + ex.getMessage(),
                    "Lỗi mở tệp", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
}
