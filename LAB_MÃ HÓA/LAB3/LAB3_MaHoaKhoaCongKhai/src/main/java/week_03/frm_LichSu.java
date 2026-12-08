package week_03;

public class frm_LichSu extends javax.swing.JFrame {

    public frm_LichSu() {
        initComponents();
        tbl_history.setModel(HistoryDao.emptyModel());
        loadData();
        setLocationRelativeTo(null);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lab_title = new javax.swing.JLabel();
        btn_refresh = new javax.swing.JButton();
        scr_history = new javax.swing.JScrollPane();
        tbl_history = new javax.swing.JTable();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Lịch sử thao tác (SQL Server)");
        setResizable(false);

        lab_title.setText("LỊCH SỬ THAO TÁC - BẢNG DBO.HISTORY");
        lab_title.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        btn_refresh.setText("Tải lại");
        btn_refresh.addActionListener(this::btn_refreshActionPerformed);
        lbl_status.setText("Đang tải...");
        scr_history.setViewportView(tbl_history);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lab_title, javax.swing.GroupLayout.PREFERRED_SIZE, 760, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btn_refresh, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(scr_history, javax.swing.GroupLayout.PREFERRED_SIZE, 760, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lbl_status, javax.swing.GroupLayout.PREFERRED_SIZE, 760, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18)));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(14)
                        .addComponent(lab_title, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btn_refresh, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(8)
                        .addComponent(scr_history, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8)
                        .addComponent(lbl_status, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(14)));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_refreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_refreshActionPerformed
        loadData();
    }//GEN-LAST:event_btn_refreshActionPerformed


    private void loadData() {
        if (!DbConfig.isReady()) {
            tbl_history.setModel(HistoryDao.emptyModel());
            lbl_status.setText("Chưa kết nối. Mở Kết nối SQL Server trong Menu.");
            return;
        }
        btn_refresh.setEnabled(false);
        lbl_status.setText("Đang tải...");

        new javax.swing.SwingWorker<javax.swing.table.DefaultTableModel, Void>() {
            @Override
            protected javax.swing.table.DefaultTableModel doInBackground() throws java.sql.SQLException {
                return HistoryDao.loadLatest(50);
            }

            @Override
            protected void done() {
                btn_refresh.setEnabled(true);
                try {
                    tbl_history.setModel(get());
                    lbl_status.setText("Đã tải " + tbl_history.getRowCount()
                            + " dòng mới nhất từ dbo.History (tối đa 50).");
                } catch (InterruptedException error) {
                    Thread.currentThread().interrupt();
                    lbl_status.setText("Tải lịch sử bị gián đoạn.");
                } catch (java.util.concurrent.ExecutionException error) {
                    tbl_history.setModel(HistoryDao.emptyModel());
                    String detail = error.getCause() instanceof java.sql.SQLException sqlError
                            ? DbConfig.connectionError(sqlError) : "Thử tải lại.";
                    lbl_status.setText("Không đọc được lịch sử. " + detail);
                }
            }
        }.execute();
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_LichSu().setVisible(true));
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lab_title;
    private javax.swing.JButton btn_refresh;
    private javax.swing.JScrollPane scr_history;
    private javax.swing.JTable tbl_history;
    private javax.swing.JLabel lbl_status;
    // End of variables declaration//GEN-END:variables
}
