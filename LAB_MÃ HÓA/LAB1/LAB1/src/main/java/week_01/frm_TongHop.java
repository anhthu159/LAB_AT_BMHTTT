package week_01;

import java.awt.EventQueue;
import javax.swing.JOptionPane;
import javax.swing.SwingWorker;
import java.util.concurrent.ExecutionException;

public class frm_TongHop extends javax.swing.JFrame {
    public frm_TongHop() {
        initComponents();
        setLocationRelativeTo(null);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lab_title = new javax.swing.JLabel();
        lab_algorithm = new javax.swing.JLabel();
        cbo_algorithm = new javax.swing.JComboBox<>();
        lbl_hint = new javax.swing.JLabel();
        lab_plain = new javax.swing.JLabel();
        txt_plaintext = new javax.swing.JTextArea();
        txt_plaintext_scroll = new javax.swing.JScrollPane();
        lab_key = new javax.swing.JLabel();
        txt_key = new javax.swing.JTextField();
        lab_cipher = new javax.swing.JLabel();
        txt_ciphertext = new javax.swing.JTextArea();
        txt_ciphertext_scroll = new javax.swing.JScrollPane();
        btn_encrypt = new javax.swing.JButton();
        btn_decrypt = new javax.swing.JButton();
        btn_open = new javax.swing.JButton();
        btn_save = new javax.swing.JButton();
        btn_sql = new javax.swing.JButton();
        btn_history = new javax.swing.JButton();
        lbl_status = new javax.swing.JLabel();

        setTitle("Chương trình tổng hợp - 6 thuật toán");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lab_title.setText("CHƯƠNG TRÌNH TỔNG HỢP 6 THUẬT TOÁN CỔ ĐIỂN");
        lab_title.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        lab_algorithm.setText("Thuật toán:");
        cbo_algorithm.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"Caesar", "Vigenere", "Rail Fence", "Playfair", "Transposition", "Autokey"}));
        cbo_algorithm.addActionListener(evt -> cbo_algorithmActionPerformed(evt));
        lbl_hint.setText("Khóa mẫu: 3");
        lab_plain.setText("Plaintext:");
        txt_plaintext.setRows(3);
        txt_plaintext.setLineWrap(true);
        txt_plaintext.setWrapStyleWord(true);
        txt_plaintext_scroll.setViewportView(txt_plaintext);
        lab_key.setText("Key:");
        txt_key.setText("3");
        lab_cipher.setText("Ciphertext:");
        txt_ciphertext.setRows(3);
        txt_ciphertext.setLineWrap(true);
        txt_ciphertext.setWrapStyleWord(true);
        txt_ciphertext_scroll.setViewportView(txt_ciphertext);
        btn_encrypt.setText("Encrypt");
        btn_encrypt.addActionListener(evt -> btn_encryptActionPerformed(evt));
        btn_decrypt.setText("Decrypt");
        btn_decrypt.addActionListener(evt -> btn_decryptActionPerformed(evt));
        btn_open.setText("Open File");
        btn_open.addActionListener(evt -> btn_openActionPerformed(evt));
        btn_save.setText("Save File");
        btn_save.addActionListener(evt -> btn_saveActionPerformed(evt));
        btn_sql.setText("Kết nối SQL Server");
        btn_sql.addActionListener(evt -> btn_sqlActionPerformed(evt));
        btn_history.setText("Xem lịch sử");
        btn_history.addActionListener(evt -> btn_historyActionPerformed(evt));
        lbl_status.setText("Sẵn sàng.");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lab_title, -2, 650, -2)
                                .addGroup(layout.createSequentialGroup()
                                        .addComponent(lab_algorithm, -2, -1, -2)
                                        .addGap(8)
                                        .addComponent(cbo_algorithm, -2, 180, -2)
                                        .addGap(8)
                                        .addComponent(lbl_hint, -2, 350, -2))
                                .addComponent(lab_plain, -2, -1, -2)
                                .addComponent(txt_plaintext_scroll, -2, 650, -2)
                                .addGroup(layout.createSequentialGroup()
                                        .addComponent(lab_key, -2, -1, -2)
                                        .addGap(8)
                                        .addComponent(txt_key, -2, 180, -2))
                                .addComponent(lab_cipher, -2, -1, -2)
                                .addComponent(txt_ciphertext_scroll, -2, 650, -2)
                                .addGroup(layout.createSequentialGroup()
                                        .addComponent(btn_encrypt, -2, 95, -2)
                                        .addGap(8)
                                        .addComponent(btn_decrypt, -2, 95, -2)
                                        .addGap(8)
                                        .addComponent(btn_open, -2, 100, -2)
                                        .addGap(8)
                                        .addComponent(btn_save, -2, 100, -2))
                                .addGroup(layout.createSequentialGroup()
                                        .addComponent(btn_sql, -2, 153, -2)
                                        .addGap(8)
                                        .addComponent(btn_history, -2, 120, -2))
                                .addComponent(lbl_status, -2, 650, -2)
                        ).addGap(12)));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(12)
                        .addComponent(lab_title, -2, 34, -2)
                        .addGap(8)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(lab_algorithm, -2, -1, -2)
                                .addComponent(cbo_algorithm, -2, 28, -2)
                                .addComponent(lbl_hint, -2, 22, -2))
                        .addGap(8)
                        .addComponent(lab_plain, -2, -1, -2)
                        .addGap(8)
                        .addComponent(txt_plaintext_scroll, -2, 70, -2)
                        .addGap(8)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(lab_key, -2, -1, -2)
                                .addComponent(txt_key, -2, 28, -2))
                        .addGap(8)
                        .addComponent(lab_cipher, -2, -1, -2)
                        .addGap(8)
                        .addComponent(txt_ciphertext_scroll, -2, 70, -2)
                        .addGap(8)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(btn_encrypt, -2, 30, -2)
                                .addComponent(btn_decrypt, -2, 30, -2)
                                .addComponent(btn_open, -2, 30, -2)
                                .addComponent(btn_save, -2, 30, -2))
                        .addGap(8)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(btn_sql, -2, 30, -2)
                                .addComponent(btn_history, -2, 30, -2))
                        .addGap(8)
                        .addComponent(lbl_status, -2, 22, -2)
                        .addGap(8)
                ));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cbo_algorithmActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_algorithmActionPerformed
        String key = CipherTongHop.sampleKey((String) cbo_algorithm.getSelectedItem());
        txt_key.setText(key);
        lbl_hint.setText("Khóa mẫu: " + key);
    }//GEN-LAST:event_cbo_algorithmActionPerformed

    private void btn_encryptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_encryptActionPerformed
        applyCipher(true);
    }//GEN-LAST:event_btn_encryptActionPerformed

    private void btn_decryptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_decryptActionPerformed
        applyCipher(false);
    }//GEN-LAST:event_btn_decryptActionPerformed

    private void btn_openActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_openActionPerformed
        String path = FileTextIO.openText(this, txt_ciphertext, false);
        if (path != null) {
            setStatus("Đã mở tệp: " + path);
        }
    }//GEN-LAST:event_btn_openActionPerformed

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_saveActionPerformed
        String path = FileTextIO.saveText(this, txt_ciphertext, "ciphertext.txt");
        if (path != null) {
            setStatus("Đã lưu tệp: " + path);
        }
    }//GEN-LAST:event_btn_saveActionPerformed

    private void btn_sqlActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_sqlActionPerformed
        new frm_KetNoiSQL().setVisible(true);
    }//GEN-LAST:event_btn_sqlActionPerformed

    private void btn_historyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_historyActionPerformed
        new frm_LichSu().setVisible(true);
    }//GEN-LAST:event_btn_historyActionPerformed

    private void applyCipher(boolean encrypt) {
        String algorithm = (String) cbo_algorithm.getSelectedItem();
        String input = (encrypt ? txt_plaintext : txt_ciphertext).getText();
        String key = txt_key.getText();
        String result;
        try {
            result = encrypt ? CipherTongHop.encrypt(algorithm, input, key)
                    : CipherTongHop.decrypt(algorithm, input, key);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
            return;
        }

        (encrypt ? txt_ciphertext : txt_plaintext).setText(result);
        String prefix = (encrypt ? "Đã mã hóa " : "Đã giải mã ") + algorithm + ". ";
        if (!DbConfig.isReady()) {
            setStatus(prefix + "Chưa kết nối SQL Server nên chưa lưu lịch sử.");
            return;
        }

        btn_encrypt.setEnabled(false);
        btn_decrypt.setEnabled(false);
        setStatus(prefix + "Đang ghi lịch sử...");
        new SwingWorker<String, Void>() {
            @Override
            protected String doInBackground() {
                return HistoryDao.tryInsert(algorithm, encrypt ? "ENCRYPT" : "DECRYPT", input, result);
            }

            @Override
            protected void done() {
                try {
                    setStatus(prefix + get());
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                    setStatus(prefix + "Đã gián đoạn khi ghi lịch sử.");
                } catch (ExecutionException ex) {
                    setStatus(prefix + "Không ghi được lịch sử.");
                } finally {
                    btn_encrypt.setEnabled(true);
                    btn_decrypt.setEnabled(true);
                }
            }
        }.execute();
    }

    private void setStatus(String message) {
        lbl_status.setText(message);
        lbl_status.setToolTipText(message);
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new frm_TongHop().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lab_title;
    private javax.swing.JLabel lab_algorithm;
    private javax.swing.JComboBox<String> cbo_algorithm;
    private javax.swing.JLabel lbl_hint;
    private javax.swing.JLabel lab_plain;
    private javax.swing.JTextArea txt_plaintext;
    private javax.swing.JScrollPane txt_plaintext_scroll;
    private javax.swing.JLabel lab_key;
    private javax.swing.JTextField txt_key;
    private javax.swing.JLabel lab_cipher;
    private javax.swing.JTextArea txt_ciphertext;
    private javax.swing.JScrollPane txt_ciphertext_scroll;
    private javax.swing.JButton btn_encrypt;
    private javax.swing.JButton btn_decrypt;
    private javax.swing.JButton btn_open;
    private javax.swing.JButton btn_save;
    private javax.swing.JButton btn_sql;
    private javax.swing.JButton btn_history;
    private javax.swing.JLabel lbl_status;
    // End of variables declaration//GEN-END:variables
}
