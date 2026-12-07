package week_02;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;

public final class HistoryDao {
    private HistoryDao() {
    }

    public static void insert(String algorithm, String operation, String username,
            int inputLength, int outputLength) throws SQLException {
        String sql = """
                INSERT INTO dbo.crypto_history (algorithm, operation, app_username, input_length, output_length)
                VALUES (?, ?, ?, ?, ?)
                """;
        try (Connection connection = DbConfig.open(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setNString(1, algorithm);
            statement.setNString(2, operation);
            statement.setNString(3, username);
            statement.setInt(4, inputLength);
            statement.setInt(5, outputLength);
            statement.executeUpdate();
        }
    }

    public static String tryInsert(String algorithm, String operation, String username, int inputLength, int outputLength) {
        if (!DbConfig.isReady()) {
            return "Chưa kết nối SQL Server, chưa lưu lịch sử.";
        }
        try {
            insert(algorithm, operation, username, inputLength, outputLength);
            return "Đã lưu lịch sử SQL Server.";
        } catch (SQLException ex) {
            return "Chưa lưu được lịch sử SQL Server. Mã lỗi " + ex.getErrorCode() + ".";
        }
    }

    public static DefaultTableModel emptyModel() {
        return new DefaultTableModel(new Object[] {
            "ID", "Thời gian (UTC)", "Thuật toán", "Thao tác", "User", "Độ dài vào", "Độ dài ra"
        }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    public static DefaultTableModel loadLatest(int count) throws SQLException {
        DefaultTableModel model = emptyModel();
        String sql = """
                SELECT TOP (?) history_id, created_at, algorithm, operation, app_username, input_length, output_length
                FROM dbo.crypto_history ORDER BY history_id DESC
                """;
        try (Connection connection = DbConfig.open(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, count);
            try (ResultSet rows = statement.executeQuery()) {
                while (rows.next()) {
                    model.addRow(new Object[] {rows.getLong(1), rows.getString(2), rows.getString(3), rows.getString(4),
                        rows.getString(5), rows.getInt(6), rows.getInt(7)});
                }
            }
        }
        return model;
    }
}
