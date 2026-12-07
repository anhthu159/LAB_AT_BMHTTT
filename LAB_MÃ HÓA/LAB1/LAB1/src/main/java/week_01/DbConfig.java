package week_01;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Properties;

/** Thông tin đăng nhập chỉ tồn tại trong phiên ứng dụng. */
public final class DbConfig {
    public static final String DATABASE = "LAB1_MaHoaCoDien";
    private static Settings current;

    private DbConfig() {
    }

    public static String testAndRemember(String server, int port, String database,
            String user, char[] password) throws SQLException {
        clear();
        if (!server.equals("127.0.0.1") && !server.equalsIgnoreCase("localhost")) {
            throw new IllegalArgumentException("Chỉ kết nối SQL Server cục bộ (127.0.0.1 hoặc localhost).");
        }
        if (!DATABASE.equalsIgnoreCase(database)) {
            throw new IllegalArgumentException("Chỉ sử dụng cơ sở dữ liệu " + DATABASE + ".");
        }
        if (port < 1 || port > 65535 || user.isBlank() || password.length == 0) {
            throw new IllegalArgumentException("Nhập cổng 1–65535, tên người dùng và mật khẩu.");
        }

        Settings candidate = new Settings(server, port, user, password);
        String message;
        try (Connection connection = connect(candidate)) {
            DatabaseMetaData metadata = connection.getMetaData();
            message = "Kết nối thành công: " + metadata.getDatabaseProductName() + " "
                    + metadata.getDatabaseProductVersion() + " — " + connection.getCatalog();
        }
        synchronized (DbConfig.class) {
            clear();
            current = new Settings(server, port, user, password.clone());
        }
        return message;
    }

    public static synchronized boolean isReady() {
        return current != null;
    }

    public static synchronized void clear() {
        if (current != null) {
            Arrays.fill(current.password(), '\0');
            current = null;
        }
    }

    public static Connection open() throws SQLException {
        Settings snapshot;
        synchronized (DbConfig.class) {
            if (current == null) {
                throw new SQLException("Chưa kết nối SQL Server.");
            }
            snapshot = new Settings(current.server(), current.port(), current.user(), current.password().clone());
        }
        try {
            return connect(snapshot);
        } finally {
            Arrays.fill(snapshot.password(), '\0');
        }
    }

    private static Connection connect(Settings settings) throws SQLException {
        String url = "jdbc:sqlserver://" + settings.server() + ":" + settings.port()
                + ";databaseName=" + DATABASE
                + ";encrypt=true;trustServerCertificate=true;loginTimeout=4;socketTimeout=5000";
        Properties properties = new Properties();
        properties.setProperty("user", settings.user());
        properties.setProperty("password", new String(settings.password()));
        Connection connection;
        try {
            connection = DriverManager.getConnection(url, properties);
        } finally {
            properties.remove("password");
        }

        try {
            if (DATABASE.equalsIgnoreCase(connection.getCatalog())) {
                return connection;
            }
            throw new SQLException("Kết nối không trỏ đến cơ sở dữ liệu LAB1.");
        } catch (SQLException ex) {
            try {
                connection.close();
            } catch (SQLException closeError) {
                ex.addSuppressed(closeError);
            }
            throw ex;
        }
    }

    static String errorStatus(SQLException ex) {
        String state = ex.getSQLState();
        if (state == null) {
            return "Chưa có kết nối SQL Server hoạt động.";
        }
        if (state.startsWith("08")) {
            return "Không kết nối được SQL Server. Kiểm tra dịch vụ, cổng TCP và driver JDBC.";
        }
        if (state.startsWith("28")) {
            return "Xác thực SQL Server thất bại.";
        }
        return "SQL Server trả về lỗi " + state + ".";
    }

    private record Settings(String server, int port, String user, char[] password) {
    }
}
