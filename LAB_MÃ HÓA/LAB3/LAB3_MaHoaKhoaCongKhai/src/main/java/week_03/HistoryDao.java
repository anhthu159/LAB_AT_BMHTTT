package week_03;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;

/** Lưu độ dài đầu vào theo byte UTF-8 và kết quả thao tác. */
public final class HistoryDao {
    private HistoryDao() {
    }

    public static void insert(String algorithm, String operation, int inputLength,
                              boolean success) throws SQLException {
        String sql = """
                INSERT INTO dbo.History (Algorithm, Operation, InputLength, Success)
                VALUES (?, ?, ?, ?)
                """;
        try (Connection connection = DbConfig.open();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, algorithm);
            statement.setString(2, operation);
            statement.setInt(3, inputLength);
            statement.setBoolean(4, success);
            statement.executeUpdate();
        }
    }

    public static String tryInsert(String algorithm, String operation, int inputLength,
                                   boolean success) {
        if (!DbConfig.isReady()) {
            return null;
        }
        try {
            insert(algorithm, operation, inputLength, success);
            return null;
        } catch (SQLException error) {
            return "Chưa lưu được lịch sử. " + DbConfig.connectionError(error);
        }
    }

    public static DefaultTableModel emptyModel() {
        return new DefaultTableModel(new Object[]{"Id", "Thời gian", "Thuật toán",
            "Thao tác", "Độ dài (byte)", "Thành công"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    public static DefaultTableModel loadLatest(int top) throws SQLException {
        if (top < 1) {
            throw new IllegalArgumentException("Số dòng cần tải phải lớn hơn 0.");
        }
        DefaultTableModel model = emptyModel();
        String sql = """
                SELECT TOP (?) Id, CreatedAt, Algorithm, Operation, InputLength, Success
                FROM dbo.History
                ORDER BY Id DESC
                """;
        try (Connection connection = DbConfig.open();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, top);
            try (ResultSet rows = statement.executeQuery()) {
                while (rows.next()) {
                    model.addRow(new Object[]{
                        rows.getLong("Id"),
                        rows.getTimestamp("CreatedAt"),
                        rows.getString("Algorithm"),
                        rows.getString("Operation"),
                        rows.getInt("InputLength"),
                        rows.getBoolean("Success") ? "Có" : "Không"
                    });
                }
            }
        }
        return model;
    }
}
