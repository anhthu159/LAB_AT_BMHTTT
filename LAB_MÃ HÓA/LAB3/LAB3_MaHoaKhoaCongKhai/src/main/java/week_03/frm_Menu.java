package week_03;

public class frm_Menu extends javax.swing.JFrame {
    public frm_Menu() {
        initComponents();
        setLocationRelativeTo(null);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lbl_tieuDe = new javax.swing.JLabel();
        lbl_chonBai = new javax.swing.JLabel();
        btn_rsa = new javax.swing.JButton();
        btn_ecc = new javax.swing.JButton();
        btn_rsaaes = new javax.swing.JButton();
        btn_signature = new javax.swing.JButton();
        btn_sql = new javax.swing.JButton();
        btn_history = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("LAB 3 – Mã hóa khóa công khai");
        setResizable(false);

        lbl_tieuDe.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 20));
        lbl_tieuDe.setText("LAB 3 – MÃ HÓA KHÓA CÔNG KHAI");
        lbl_chonBai.setText("Chọn bài thực hành. Bài 3.1 chạy riêng bằng Run File trên RSADemo.java.");
        btn_rsa.setText("3.2 RSA (Swing)");
        btn_rsa.addActionListener(this::btn_rsaActionPerformed);
        btn_ecc.setText("3.3 ECC");
        btn_ecc.addActionListener(this::btn_eccActionPerformed);
        btn_rsaaes.setText("3.4 RSA + AES");
        btn_rsaaes.addActionListener(this::btn_rsaaesActionPerformed);
        btn_signature.setText("3.5 Chữ ký ECDSA");
        btn_signature.addActionListener(this::btn_signatureActionPerformed);
        btn_sql.setText("Kết nối SQL Server");
        btn_sql.addActionListener(this::btn_sqlActionPerformed);
        btn_history.setText("Xem lịch sử");
        btn_history.addActionListener(this::btn_historyActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lbl_tieuDe, javax.swing.GroupLayout.PREFERRED_SIZE, 620, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lbl_chonBai, javax.swing.GroupLayout.PREFERRED_SIZE, 620, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btn_rsa, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10)
                        .addComponent(btn_ecc, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10)
                        .addComponent(btn_rsaaes, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btn_signature, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10)
                        .addComponent(btn_sql, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10)
                        .addComponent(btn_history, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18)));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16)
                .addComponent(lbl_tieuDe, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10)
                .addComponent(lbl_chonBai, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_rsa, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_ecc, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_rsaaes, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_signature, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_sql, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_history, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16)));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_rsaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_rsaActionPerformed
        new frm_RSA().setVisible(true);
    }//GEN-LAST:event_btn_rsaActionPerformed

    private void btn_eccActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_eccActionPerformed
        new frm_ECC().setVisible(true);
    }//GEN-LAST:event_btn_eccActionPerformed

    private void btn_rsaaesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_rsaaesActionPerformed
        new frm_RSA_AES().setVisible(true);
    }//GEN-LAST:event_btn_rsaaesActionPerformed

    private void btn_signatureActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_signatureActionPerformed
        new frm_ECC_Signature().setVisible(true);
    }//GEN-LAST:event_btn_signatureActionPerformed

    private void btn_sqlActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_sqlActionPerformed
        new frm_KetNoiSQL().setVisible(true);
    }//GEN-LAST:event_btn_sqlActionPerformed

    private void btn_historyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_historyActionPerformed
        new frm_LichSu().setVisible(true);
    }//GEN-LAST:event_btn_historyActionPerformed

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_Menu().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lbl_tieuDe;
    private javax.swing.JLabel lbl_chonBai;
    private javax.swing.JButton btn_rsa;
    private javax.swing.JButton btn_ecc;
    private javax.swing.JButton btn_rsaaes;
    private javax.swing.JButton btn_signature;
    private javax.swing.JButton btn_sql;
    private javax.swing.JButton btn_history;
    // End of variables declaration//GEN-END:variables
}
