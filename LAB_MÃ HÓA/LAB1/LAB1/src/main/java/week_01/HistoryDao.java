package week_01;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;

public final class HistoryDao {
    private HistoryDao() {
    }

    public static void insert(String algorithm, String operation, String input, String result)
            throws SQLException {
        String sql = "INSERT INTO dbo.history(algorithm, operation, input_text, result_text) VALUES (?, ?, ?, ?)";
        try (Connection connection = DbConfig.open();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setNString(1, algorithm);
            statement.setString(2, operation);
            statement.setNString(3, input);
            statement.setNString(4, result);
            statement.executeUpdate();
        }
    }

    public static String tryInsert(String algorithm, String operation, String input, String result) {
        if (!DbConfig.isReady()) {
            return "Chưa kết nối SQL Server nên chưa lưu lịch sử.";
        }
        try {
            insert(algorithm, operation, input, result);
            return "Đã lưu lịch sử vào SQL Server.";
        } catch (SQLException ex) {
            return "Lỗi lưu lịch sử: " + DbConfig.errorStatus(ex);
        }
    }

    public static DefaultTableModel emptyModel() {
        return new DefaultTableModel(
                new Object[]{"ID", "Thời gian", "Thuật toán", "Thao tác", "Đầu vào", "Kết quả"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    public static DefaultTableModel loadLatest(int top) throws SQLException {
        if (top < 1 || top > 50) {
            throw new IllegalArgumentException("Số dòng lịch sử phải từ 1 đến 50.");
        }
        DefaultTableModel model = emptyModel();
        String sql = "SELECT TOP (?) id, created_at, algorithm, operation, input_text, result_text "
                + "FROM dbo.history ORDER BY id DESC";
        try (Connection connection = DbConfig.open();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, top);
            try (ResultSet rows = statement.executeQuery()) {
                while (rows.next()) {
                    model.addRow(new Object[]{rows.getLong(1), rows.getTimestamp(2),
                        rows.getNString(3), rows.getString(4), rows.getNString(5), rows.getNString(6)});
                }
            }
        }
        return model;
    }
}
