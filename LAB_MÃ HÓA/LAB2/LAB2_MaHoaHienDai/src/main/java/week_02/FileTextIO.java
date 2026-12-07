package week_02;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.filechooser.FileNameExtensionFilter;

public final class FileTextIO {
    private FileTextIO() {
    }

    private static JFileChooser chooser() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("Text file (*.txt)", "txt"));
        return chooser;
    }

    static String read(Path path) throws IOException {
        return Files.readString(path, StandardCharsets.UTF_8);
    }

    static void write(Path path, String content) throws IOException {
        Files.writeString(path, content, StandardCharsets.UTF_8);
    }

    public static String openText(JFrame parent, JTextArea target) {
        JFileChooser chooser = chooser();
        if (chooser.showOpenDialog(parent) != JFileChooser.APPROVE_OPTION) {
            return null;
        }
        Path selected = chooser.getSelectedFile().toPath();
        String content = readSelected(parent, selected);
        if (content == null) {
            return null;
        }
        target.setText(content);
        return selected.toAbsolutePath().toString();
    }

    public static String openString(JFrame parent) {
        JFileChooser chooser = chooser();
        if (chooser.showOpenDialog(parent) != JFileChooser.APPROVE_OPTION) {
            return null;
        }
        return readSelected(parent, chooser.getSelectedFile().toPath());
    }

    private static String readSelected(JFrame parent, Path path) {
        try {
            return read(path);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(parent, ex.getMessage(), "Lỗi mở tệp", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    public static String saveText(JFrame parent, JTextArea source, String defaultName) {
        return saveString(parent, source.getText(), defaultName);
    }

    public static String saveString(JFrame parent, String content, String defaultName) {
        JFileChooser chooser = chooser();
        chooser.setSelectedFile(chooser.getCurrentDirectory().toPath().resolve(defaultName).toFile());
        if (chooser.showSaveDialog(parent) != JFileChooser.APPROVE_OPTION) {
            return null;
        }
        Path path = chooser.getSelectedFile().toPath();
        if (!path.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".txt")) {
            path = path.resolveSibling(path.getFileName() + ".txt");
        }
        if (Files.exists(path) && JOptionPane.showConfirmDialog(parent,
                "Ghi đè tệp " + path.getFileName() + "?", "Xác nhận lưu tệp",
                JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
            return null;
        }
        try {
            write(path, content);
            return path.toAbsolutePath().toString();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(parent, ex.getMessage(), "Lỗi lưu tệp", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
}
