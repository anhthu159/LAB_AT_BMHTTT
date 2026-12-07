package week_01;

import java.awt.EventQueue;
import java.sql.SQLException;
import java.util.concurrent.ExecutionException;
import javax.swing.SwingWorker;
import javax.swing.table.DefaultTableModel;

public class frm_LichSu extends javax.swing.JFrame {
    public frm_LichSu() {
        initComponents();
        setLocationRelativeTo(null);
        tbl_history.setModel(HistoryDao.emptyModel());
        loadData();
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lab_title = new javax.swing.JLabel();
        tbl_history = new javax.swing.JTable();
        tbl_history_scroll = new javax.swing.JScrollPane();
        btn_refresh = new javax.swing.JButton();
        lbl_status = new javax.swing.JLabel();

        setTitle("Lịch sử thao tác (SQL Server)");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lab_title.setText("LỊCH SỬ THAO TÁC - BẢNG DBO.HISTORY");
        lab_title.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        tbl_history_scroll.setViewportView(tbl_history);
        btn_refresh.setText("Tải lại");
        btn_refresh.addActionListener(evt -> btn_refreshActionPerformed(evt));
        lbl_status.setText("Đang tải...");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lab_title, -2, 740, -2)
                                .addComponent(tbl_history_scroll, -2, 740, -2)
                                .addGroup(layout.createSequentialGroup()
                                        .addComponent(btn_refresh, -2, 110, -2)
                                        .addGap(8)
                                        .addComponent(lbl_status, -2, 620, -2))
                        ).addGap(12)));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(12)
                        .addComponent(lab_title, -2, 34, -2)
                        .addGap(8)
                        .addComponent(tbl_history_scroll, -2, 260, -2)
                        .addGap(8)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(btn_refresh, -2, 30, -2)
                                .addComponent(lbl_status, -2, 22, -2))
                        .addGap(8)
                ));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_refreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_refreshActionPerformed
        loadData();
    }//GEN-LAST:event_btn_refreshActionPerformed

    private void loadData() {
        if (!DbConfig.isReady()) {
            tbl_history.setModel(HistoryDao.emptyModel());
            lbl_status.setText("Chưa kết nối SQL Server. Hãy dùng Test Connection.");
            return;
        }
        btn_refresh.setEnabled(false);
        lbl_status.setText("Đang tải...");
        new SwingWorker<DefaultTableModel, Void>() {
            @Override
            protected DefaultTableModel doInBackground() throws SQLException {
                return HistoryDao.loadLatest(50);
            }

            @Override
            protected void done() {
                try {
                    tbl_history.setModel(get());
                    lbl_status.setText("Đã tải " + tbl_history.getRowCount() + " dòng mới nhất từ dbo.history.");
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                    lbl_status.setText("Tải lịch sử bị gián đoạn.");
                } catch (ExecutionException ex) {
                    Throwable cause = ex.getCause();
                    String message = cause instanceof SQLException sqlError
                            ? DbConfig.errorStatus(sqlError) : "Không tải được dữ liệu.";
                    lbl_status.setText("Không đọc được lịch sử: " + message);
                } finally {
                    btn_refresh.setEnabled(true);
                }
            }
        }.execute();
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new frm_LichSu().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lab_title;
    private javax.swing.JTable tbl_history;
    private javax.swing.JScrollPane tbl_history_scroll;
    private javax.swing.JButton btn_refresh;
    private javax.swing.JLabel lbl_status;
    // End of variables declaration//GEN-END:variables
}
