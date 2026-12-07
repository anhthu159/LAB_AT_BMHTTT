package week_01;

import java.awt.EventQueue;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;
import javax.swing.JOptionPane;
import javax.swing.SwingWorker;

public class frm_KetNoiSQL extends javax.swing.JFrame {
    public frm_KetNoiSQL() {
        initComponents();
        setLocationRelativeTo(null);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lab_title = new javax.swing.JLabel();
        lab_server = new javax.swing.JLabel();
        txt_server = new javax.swing.JTextField();
        lab_port = new javax.swing.JLabel();
        txt_port = new javax.swing.JTextField();
        lab_db = new javax.swing.JLabel();
        txt_database = new javax.swing.JTextField();
        lab_user = new javax.swing.JLabel();
        txt_user = new javax.swing.JTextField();
        lab_password = new javax.swing.JLabel();
        txt_password = new javax.swing.JPasswordField();
        btn_test = new javax.swing.JButton();
        btn_history = new javax.swing.JButton();
        lbl_status = new javax.swing.JLabel();

        setTitle("Kết nối Microsoft SQL Server");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lab_title.setText("KẾT NỐI MICROSOFT SQL SERVER");
        lab_title.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        lab_server.setText("Server:");
        txt_server.setText("127.0.0.1");
        lab_port.setText("Port:");
        txt_port.setText("14333");
        lab_db.setText("Database:");
        txt_database.setText("LAB1_MaHoaCoDien");
        txt_database.setEditable(false);
        lab_user.setText("User:");
        txt_user.setText("lab1_user");
        lab_password.setText("Password:");
        btn_test.setText("Test Connection");
        btn_test.addActionListener(evt -> btn_testActionPerformed(evt));
        btn_history.setText("Xem lịch sử");
        btn_history.addActionListener(evt -> btn_historyActionPerformed(evt));
        lbl_status.setText("Chưa kết nối.");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lab_title, -2, 535, -2)
                                .addGroup(layout.createSequentialGroup()
                                        .addComponent(lab_server, -2, 90, -2)
                                        .addGap(8)
                                        .addComponent(txt_server, -2, 330, -2))
                                .addGroup(layout.createSequentialGroup()
                                        .addComponent(lab_port, -2, 90, -2)
                                        .addGap(8)
                                        .addComponent(txt_port, -2, 120, -2))
                                .addGroup(layout.createSequentialGroup()
                                        .addComponent(lab_db, -2, 90, -2)
                                        .addGap(8)
                                        .addComponent(txt_database, -2, 330, -2))
                                .addGroup(layout.createSequentialGroup()
                                        .addComponent(lab_user, -2, 90, -2)
                                        .addGap(8)
                                        .addComponent(txt_user, -2, 330, -2))
                                .addGroup(layout.createSequentialGroup()
                                        .addComponent(lab_password, -2, 90, -2)
                                        .addGap(8)
                                        .addComponent(txt_password, -2, 330, -2))
                                .addGroup(layout.createSequentialGroup()
                                        .addComponent(btn_test, -2, 150, -2)
                                        .addGap(8)
                                        .addComponent(btn_history, -2, 130, -2))
                                .addComponent(lbl_status, -2, 535, -2)
                        ).addGap(12)));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(12)
                        .addComponent(lab_title, -2, 34, -2)
                        .addGap(8)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(lab_server, -2, -1, -2)
                                .addComponent(txt_server, -2, 27, -2))
                        .addGap(8)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(lab_port, -2, -1, -2)
                                .addComponent(txt_port, -2, 27, -2))
                        .addGap(8)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(lab_db, -2, -1, -2)
                                .addComponent(txt_database, -2, 27, -2))
                        .addGap(8)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(lab_user, -2, -1, -2)
                                .addComponent(txt_user, -2, 27, -2))
                        .addGap(8)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(lab_password, -2, -1, -2)
                                .addComponent(txt_password, -2, 27, -2))
                        .addGap(8)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(btn_test, -2, 30, -2)
                                .addComponent(btn_history, -2, 30, -2))
                        .addGap(8)
                        .addComponent(lbl_status, -2, 42, -2)
                        .addGap(8)
                ));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_testActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_testActionPerformed
        testConnection();
    }//GEN-LAST:event_btn_testActionPerformed

    private void btn_historyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_historyActionPerformed
        new frm_LichSu().setVisible(true);
    }//GEN-LAST:event_btn_historyActionPerformed

    private void testConnection() {
        int port;
        try {
            port = Integer.parseInt(txt_port.getText().trim());
            if (port < 1 || port > 65535) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException ex) {
            showError("Port phải là số nguyên từ 1 đến 65535.");
            return;
        }

        String server = txt_server.getText().trim();
        String database = txt_database.getText().trim();
        String user = txt_user.getText().trim();
        char[] password = txt_password.getPassword();
        txt_password.setText("");
        btn_test.setEnabled(false);
        lbl_status.setText("Đang kiểm tra kết nối...");
        new SwingWorker<String, Void>() {
            @Override
            protected String doInBackground() throws SQLException {
                try {
                    return DbConfig.testAndRemember(server, port, database, user, password);
                } finally {
                    Arrays.fill(password, '\0');
                }
            }

            @Override
            protected void done() {
                try {
                    String message = get();
                    lbl_status.setText(message);
                    lbl_status.setToolTipText(message);
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                    showError("Kiểm tra kết nối bị gián đoạn.");
                } catch (ExecutionException ex) {
                    Throwable cause = ex.getCause();
                    if (cause instanceof IllegalArgumentException) {
                        showError(cause.getMessage());
                    } else if (cause instanceof SQLException sqlError) {
                        showError(DbConfig.errorStatus(sqlError));
                    } else {
                        showError("Không thể kiểm tra kết nối SQL Server.");
                    }
                } finally {
                    btn_test.setEnabled(true);
                }
            }
        }.execute();
    }

    private void showError(String message) {
        lbl_status.setText(message);
        lbl_status.setToolTipText(message);
        JOptionPane.showMessageDialog(this, message, "Không kết nối được SQL Server", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new frm_KetNoiSQL().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lab_title;
    private javax.swing.JLabel lab_server;
    private javax.swing.JTextField txt_server;
    private javax.swing.JLabel lab_port;
    private javax.swing.JTextField txt_port;
    private javax.swing.JLabel lab_db;
    private javax.swing.JTextField txt_database;
    private javax.swing.JLabel lab_user;
    private javax.swing.JTextField txt_user;
    private javax.swing.JLabel lab_password;
    private javax.swing.JPasswordField txt_password;
    private javax.swing.JButton btn_test;
    private javax.swing.JButton btn_history;
    private javax.swing.JLabel lbl_status;
    // End of variables declaration//GEN-END:variables
}
