package week_02;

public class frm_AES_CTR extends javax.swing.JFrame {

    public frm_AES_CTR() {
        initComponents();
        setLocationRelativeTo(null);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lab_title = new javax.swing.JLabel();
        lab_plaintext = new javax.swing.JLabel();
        scr_plaintext = new javax.swing.JScrollPane();
        txt_plaintext = new javax.swing.JTextArea();
        lab_key = new javax.swing.JLabel();
        txt_key = new javax.swing.JTextField();
        btn_genkey = new javax.swing.JButton();
        lab_param = new javax.swing.JLabel();
        txt_nonce = new javax.swing.JTextField();
        btn_gennonce = new javax.swing.JButton();
        lab_ciphertext = new javax.swing.JLabel();
        scr_ciphertext = new javax.swing.JScrollPane();
        txt_ciphertext = new javax.swing.JTextArea();
        btn_encrypt = new javax.swing.JButton();
        btn_decrypt = new javax.swing.JButton();
        btn_save = new javax.swing.JButton();
        btn_open = new javax.swing.JButton();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("AES-CTR Cipher");
        setResizable(false);

        lab_title.setText("BÀI NÂNG CAO 01 - AES-256 CHẾ ĐỘ CTR");
        lab_title.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        lab_plaintext.setText("Plaintext:");
        txt_plaintext.setLineWrap(true);
        txt_plaintext.setWrapStyleWord(true);
        txt_plaintext.setRows(3);
        lab_key.setText("Key (Base64):");
        btn_genkey.setText("Generate Key");
        btn_genkey.addActionListener(this::btn_genkeyActionPerformed);
        lab_param.setText("Nonce (Base64):");
        btn_gennonce.setText("Generate Nonce");
        btn_gennonce.addActionListener(this::btn_gennonceActionPerformed);
        lab_ciphertext.setText("Ciphertext:");
        txt_ciphertext.setLineWrap(true);
        txt_ciphertext.setWrapStyleWord(false);
        txt_ciphertext.setRows(3);
        btn_encrypt.setText("Encrypt");
        btn_encrypt.addActionListener(this::btn_encryptActionPerformed);
        btn_decrypt.setText("Decrypt");
        btn_decrypt.addActionListener(this::btn_decryptActionPerformed);
        btn_save.setText("Save File");
        btn_save.addActionListener(this::btn_saveActionPerformed);
        btn_open.setText("Open File");
        btn_open.addActionListener(this::btn_openActionPerformed);
        lbl_status.setText("Sẵn sàng.");
        scr_plaintext.setViewportView(txt_plaintext);
        scr_ciphertext.setViewportView(txt_ciphertext);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lab_title, javax.swing.GroupLayout.PREFERRED_SIZE, 685, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lab_plaintext, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(10)
                                .addComponent(scr_plaintext, javax.swing.GroupLayout.PREFERRED_SIZE, 570, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lab_key, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(10)
                                .addComponent(txt_key, javax.swing.GroupLayout.PREFERRED_SIZE, 414, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(10)
                                .addComponent(btn_genkey, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lab_param, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(10)
                                .addComponent(txt_nonce, javax.swing.GroupLayout.PREFERRED_SIZE, 414, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(10)
                                .addComponent(btn_gennonce, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lab_ciphertext, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(10)
                                .addComponent(scr_ciphertext, javax.swing.GroupLayout.PREFERRED_SIZE, 570, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(105)
                                .addGap(10)
                                .addComponent(btn_encrypt, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(10)
                                .addComponent(btn_decrypt, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(10)
                                .addComponent(btn_save, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(10)
                                .addComponent(btn_open, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(105)
                                .addGap(10)
                                .addComponent(lbl_status, javax.swing.GroupLayout.PREFERRED_SIZE, 570, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18)));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(14)
                        .addComponent(lab_title, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lab_plaintext, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(scr_plaintext, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(8)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lab_key, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txt_key, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn_genkey, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(8)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lab_param, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txt_nonce, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn_gennonce, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(8)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lab_ciphertext, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(scr_ciphertext, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(8)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btn_encrypt, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn_decrypt, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn_save, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn_open, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(8)
                        .addComponent(lbl_status, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(14)));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_genkeyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_genkeyActionPerformed
        txt_key.setText(AESCTRCipher.newKey());
        LabSwing.status(lbl_status, "Đã tạo Key ngẫu nhiên 32 byte.");
    }//GEN-LAST:event_btn_genkeyActionPerformed

    private void btn_gennonceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_gennonceActionPerformed
        txt_nonce.setText(AESCTRCipher.newNonce());
        LabSwing.status(lbl_status, "Đã tạo nonce 12 byte. Tạo nonce mới cho mỗi lần mã hóa.");
    }//GEN-LAST:event_btn_gennonceActionPerformed

    private void btn_encryptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_encryptActionPerformed
        LabSwing.crypt(this, lbl_status, "AES-CTR", true, null,
                txt_plaintext, txt_ciphertext, text -> AESCTRCipher.encrypt(text, txt_key.getText(), txt_nonce.getText()));
    }//GEN-LAST:event_btn_encryptActionPerformed

    private void btn_decryptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_decryptActionPerformed
        LabSwing.crypt(this, lbl_status, "AES-CTR", false, null,
                txt_ciphertext, txt_plaintext, text -> AESCTRCipher.decrypt(text, txt_key.getText(), txt_nonce.getText()));
    }//GEN-LAST:event_btn_decryptActionPerformed

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_saveActionPerformed
        LabSwing.save(this, lbl_status, txt_ciphertext, "aes_ctr_ciphertext.txt",
                () -> AESCTRCipher.toFile(txt_nonce.getText(), txt_ciphertext.getText()));
    }//GEN-LAST:event_btn_saveActionPerformed

    private void btn_openActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_openActionPerformed
        LabSwing.open(this, lbl_status, txt_ciphertext, txt_nonce, AESCTRCipher::fromFile);
    }//GEN-LAST:event_btn_openActionPerformed

    public static void main(String[] args) {
        LabSwing.launch(frm_AES_CTR::new);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lab_title;
    private javax.swing.JLabel lab_plaintext;
    private javax.swing.JScrollPane scr_plaintext;
    private javax.swing.JTextArea txt_plaintext;
    private javax.swing.JLabel lab_key;
    private javax.swing.JTextField txt_key;
    private javax.swing.JButton btn_genkey;
    private javax.swing.JLabel lab_param;
    private javax.swing.JTextField txt_nonce;
    private javax.swing.JButton btn_gennonce;
    private javax.swing.JLabel lab_ciphertext;
    private javax.swing.JScrollPane scr_ciphertext;
    private javax.swing.JTextArea txt_ciphertext;
    private javax.swing.JButton btn_encrypt;
    private javax.swing.JButton btn_decrypt;
    private javax.swing.JButton btn_save;
    private javax.swing.JButton btn_open;
    private javax.swing.JLabel lbl_status;
    // End of variables declaration//GEN-END:variables
}
