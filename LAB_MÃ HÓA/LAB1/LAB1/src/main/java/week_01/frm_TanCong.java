package week_01;

import java.awt.EventQueue;
import javax.swing.JOptionPane;

public class frm_TanCong extends javax.swing.JFrame {
    public frm_TanCong() {
        initComponents();
        setLocationRelativeTo(null);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lab_title = new javax.swing.JLabel();
        lab_cipher = new javax.swing.JLabel();
        txt_cipher = new javax.swing.JTextArea();
        txt_cipher_scroll = new javax.swing.JScrollPane();
        btn_bruteforce = new javax.swing.JButton();
        btn_frequency = new javax.swing.JButton();
        lab_plain = new javax.swing.JLabel();
        txt_known_plain = new javax.swing.JTextField();
        lab_known_cipher = new javax.swing.JLabel();
        txt_known_cipher = new javax.swing.JTextField();
        btn_known = new javax.swing.JButton();
        lab_result = new javax.swing.JLabel();
        txt_result = new javax.swing.JTextArea();
        txt_result_scroll = new javax.swing.JScrollPane();
        lbl_status = new javax.swing.JLabel();

        setTitle("Phân tích mật mã cổ điển");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lab_title.setText("PHÂN TÍCH (TẤN CÔNG) MẬT MÃ CỔ ĐIỂN");
        lab_title.setFont(new java.awt.Font("Segoe UI", 1, 18));
        lab_cipher.setText("Ciphertext:");
        txt_cipher.setRows(2);
        txt_cipher.setLineWrap(true);
        txt_cipher.setWrapStyleWord(true);
        txt_cipher_scroll.setViewportView(txt_cipher);
        btn_bruteforce.setText("Brute Force Caesar");
        btn_bruteforce.addActionListener(evt -> btn_bruteforceActionPerformed(evt));
        btn_frequency.setText("Frequency Analysis");
        btn_frequency.addActionListener(evt -> btn_frequencyActionPerformed(evt));
        lab_plain.setText("Bản rõ đã biết:");
        txt_known_plain.setText("HELLO");
        lab_known_cipher.setText("Bản mã:");
        txt_known_cipher.setText("RIJVS");
        btn_known.setText("Known Plaintext (Vigenere)");
        btn_known.addActionListener(evt -> btn_knownActionPerformed(evt));
        lab_result.setText("Kết quả:");
        txt_result.setFont(new java.awt.Font("Monospaced", 0, 13));
        txt_result.setRows(12);
        txt_result.setEditable(false);
        txt_result_scroll.setViewportView(txt_result);
        lbl_status.setText("Sẵn sàng.");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lab_title, -2, 640, -2)
                                .addComponent(lab_cipher, -2, -1, -2)
                                .addComponent(txt_cipher_scroll, -2, 640, -2)
                                .addGroup(layout.createSequentialGroup()
                                        .addComponent(btn_bruteforce, -2, 175, -2)
                                        .addGap(8)
                                        .addComponent(btn_frequency, -2, 175, -2))
                                .addGroup(layout.createSequentialGroup()
                                        .addComponent(lab_plain, -2, -1, -2)
                                        .addGap(8)
                                        .addComponent(txt_known_plain, -2, 145, -2)
                                        .addGap(8)
                                        .addComponent(lab_known_cipher, -2, -1, -2)
                                        .addGap(8)
                                        .addComponent(txt_known_cipher, -2, 145, -2))
                                .addComponent(btn_known, -2, 218, -2)
                                .addComponent(lab_result, -2, -1, -2)
                                .addComponent(txt_result_scroll, -2, 640, -2)
                                .addComponent(lbl_status, -2, 640, -2)
                        ).addGap(12)));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(12)
                        .addComponent(lab_title, -2, 34, -2)
                        .addGap(8)
                        .addComponent(lab_cipher, -2, -1, -2)
                        .addGap(8)
                        .addComponent(txt_cipher_scroll, -2, 54, -2)
                        .addGap(8)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(btn_bruteforce, -2, 30, -2)
                                .addComponent(btn_frequency, -2, 30, -2))
                        .addGap(8)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(lab_plain, -2, -1, -2)
                                .addComponent(txt_known_plain, -2, 28, -2)
                                .addComponent(lab_known_cipher, -2, -1, -2)
                                .addComponent(txt_known_cipher, -2, 28, -2))
                        .addGap(8)
                        .addComponent(btn_known, -2, 30, -2)
                        .addGap(8)
                        .addComponent(lab_result, -2, -1, -2)
                        .addGap(8)
                        .addComponent(txt_result_scroll, -2, 236, -2)
                        .addGap(8)
                        .addComponent(lbl_status, -2, 22, -2)
                        .addGap(8)
                ));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_bruteforceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_bruteforceActionPerformed
        analyze(true);
    }//GEN-LAST:event_btn_bruteforceActionPerformed

    private void btn_frequencyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_frequencyActionPerformed
        analyze(false);
    }//GEN-LAST:event_btn_frequencyActionPerformed

    private void btn_knownActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_knownActionPerformed
        try {
            String key = AttackDemos.knownPlaintext(txt_known_plain.getText(), txt_known_cipher.getText());
            displayResult("Khóa Vigenère suy ra từng vị trí: " + key
                    + "\nNếu khóa ngắn hơn bản rõ, khóa sẽ lặp lại.");
            lbl_status.setText("Khóa suy ra: " + key);
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }//GEN-LAST:event_btn_knownActionPerformed

    private void analyze(boolean bruteForce) {
        String cipher = txt_cipher.getText().trim();
        if (cipher.isEmpty()) {
            showError("Hãy nhập Ciphertext.");
            return;
        }
        try {
            displayResult(bruteForce ? AttackDemos.caesarBruteForce(cipher) : AttackDemos.frequency(cipher));
            lbl_status.setText(bruteForce ? "Đã thử đủ 26 khóa Caesar." : "Đã thống kê tần suất chữ cái.");
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    private void displayResult(String result) {
        txt_result.setText(result);
        txt_result.setCaretPosition(0);
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new frm_TanCong().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lab_title;
    private javax.swing.JLabel lab_cipher;
    private javax.swing.JTextArea txt_cipher;
    private javax.swing.JScrollPane txt_cipher_scroll;
    private javax.swing.JButton btn_bruteforce;
    private javax.swing.JButton btn_frequency;
    private javax.swing.JLabel lab_plain;
    private javax.swing.JTextField txt_known_plain;
    private javax.swing.JLabel lab_known_cipher;
    private javax.swing.JTextField txt_known_cipher;
    private javax.swing.JButton btn_known;
    private javax.swing.JLabel lab_result;
    private javax.swing.JTextArea txt_result;
    private javax.swing.JScrollPane txt_result_scroll;
    private javax.swing.JLabel lbl_status;
    // End of variables declaration//GEN-END:variables
}
