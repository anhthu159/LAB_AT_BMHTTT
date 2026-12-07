package week_01;

import java.awt.EventQueue;
import javax.swing.JOptionPane;

public class frm_RailFence extends javax.swing.JFrame {
    public frm_RailFence() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txt_plaintext = new javax.swing.JTextArea();
        jLabel3 = new javax.swing.JLabel();
        txt_key = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txt_ciphertext = new javax.swing.JTextArea();
        btn_encrypt = new javax.swing.JButton();
        btn_decrypt = new javax.swing.JButton();
        btn_open = new javax.swing.JButton();
        btn_save = new javax.swing.JButton();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Rail Fence Cipher");

        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        jLabel1.setText("MẬT MÃ RAIL FENCE");

        jLabel2.setText("Plaintext:");

        txt_plaintext.setLineWrap(true);
        txt_plaintext.setRows(3);
        txt_plaintext.setWrapStyleWord(true);
        jScrollPane1.setViewportView(txt_plaintext);

        jLabel3.setText("Key:");

        txt_key.setText("3");

        jLabel4.setText("Số hàng (rails) >= 2, ví dụ 3");

        jLabel5.setText("Ciphertext:");

        txt_ciphertext.setLineWrap(true);
        txt_ciphertext.setRows(3);
        txt_ciphertext.setWrapStyleWord(true);
        jScrollPane2.setViewportView(txt_ciphertext);

        btn_encrypt.setText("Encrypt");
        btn_encrypt.addActionListener(evt -> btn_encryptActionPerformed(evt));

        btn_decrypt.setText("Decrypt");
        btn_decrypt.addActionListener(evt -> btn_decryptActionPerformed(evt));

        btn_open.setText("Open Ciphertext File");
        btn_open.addActionListener(evt -> btn_openActionPerformed(evt));

        btn_save.setText("Save Ciphertext File");
        btn_save.addActionListener(evt -> btn_saveActionPerformed(evt));

        lbl_status.setText("Sẵn sàng.");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createSequentialGroup()
                .addGap(12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel1, -2, -1, -2)
                        .addComponent(jLabel2, -2, -1, -2)
                        .addComponent(jScrollPane1, 0, 570, 32767)
                        .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel3, -2, -1, -2)
                                .addGap(12)
                                .addComponent(txt_key, -2, 110, -2)
                                .addGap(12)
                                .addComponent(jLabel4, -2, -1, -2))
                        .addComponent(jLabel5, -2, -1, -2)
                        .addComponent(jScrollPane2, 0, 570, 32767)
                        .addGroup(layout.createSequentialGroup()
                                .addComponent(btn_encrypt, -2, 92, -2)
                                .addGap(6)
                                .addComponent(btn_decrypt, -2, 92, -2)
                                .addGap(6)
                                .addComponent(btn_open, -2, 180, -2)
                                .addGap(6)
                                .addComponent(btn_save, -2, 180, -2))
                        .addComponent(lbl_status, 0, 570, 32767))
                .addGap(12)
        );
        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addGap(12)
                .addComponent(jLabel1, -2, -1, -2)
                .addGap(10)
                .addComponent(jLabel2, -2, -1, -2)
                .addGap(4)
                .addComponent(jScrollPane1, 0, 72, 32767)
                .addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel3, -2, -1, -2)
                        .addComponent(txt_key, -2, 28, -2)
                        .addComponent(jLabel4, -2, -1, -2))
                .addGap(8)
                .addComponent(jLabel5, -2, -1, -2)
                .addGap(4)
                .addComponent(jScrollPane2, 0, 72, 32767)
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btn_encrypt, -2, 30, -2)
                        .addComponent(btn_decrypt, -2, 30, -2)
                        .addComponent(btn_open, -2, 30, -2)
                        .addComponent(btn_save, -2, 30, -2))
                .addGap(8)
                .addComponent(lbl_status, -2, -1, -2)
                .addGap(12)
        );
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_encryptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_encryptActionPerformed
        applyCipher(true);
    }//GEN-LAST:event_btn_encryptActionPerformed

    private void btn_decryptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_decryptActionPerformed
        applyCipher(false);
    }//GEN-LAST:event_btn_decryptActionPerformed

    private void btn_openActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_openActionPerformed
        showFileStatus("Đã mở tệp: ", FileTextIO.openText(this, txt_ciphertext, false));
    }//GEN-LAST:event_btn_openActionPerformed

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_saveActionPerformed
        showFileStatus("Đã lưu tệp: ",
                FileTextIO.saveText(this, txt_ciphertext, "railfence_ciphertext.txt"));
    }//GEN-LAST:event_btn_saveActionPerformed

    private void applyCipher(boolean encrypt) {
        String input = (encrypt ? txt_plaintext : txt_ciphertext).getText();
        if (input.isEmpty()) {
            JOptionPane.showMessageDialog(this, encrypt
                    ? "Hãy nhập Plaintext trước khi mã hóa."
                    : "Hãy nhập Ciphertext trước khi giải mã.");
            return;
        }

        try {
            int key = Integer.parseInt(txt_key.getText().trim());
            if (encrypt) {
                txt_ciphertext.setText(RailFenceCipher.encrypt(input, key));
            } else {
                txt_plaintext.setText(RailFenceCipher.decrypt(input, key));
            }
            String action = encrypt ? "mã hóa" : "giải mã";
            lbl_status.setText("Đã " + action + " với " + key + " hàng.");
            lbl_status.setToolTipText(null);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Số hàng phải là số nguyên, ví dụ 3.",
                    "Khóa không hợp lệ", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showFileStatus(String action, String path) {
        if (path != null) {
            lbl_status.setText(action + path);
            lbl_status.setToolTipText(action + path);
        }
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new frm_RailFence().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea txt_plaintext;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JTextField txt_key;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea txt_ciphertext;
    private javax.swing.JButton btn_encrypt;
    private javax.swing.JButton btn_decrypt;
    private javax.swing.JButton btn_open;
    private javax.swing.JButton btn_save;
    private javax.swing.JLabel lbl_status;
    // End of variables declaration//GEN-END:variables
}
