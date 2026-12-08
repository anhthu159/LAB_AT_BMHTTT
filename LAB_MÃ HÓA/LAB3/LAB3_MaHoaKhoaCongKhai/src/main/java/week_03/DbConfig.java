package week_03;

import com.microsoft.sqlserver.jdbc.SQLServerDataSource;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Arrays;
import java.util.Locale;

public final class DbConfig {
    public static final String DATABASE = "LAB3_MaHoaKhoaCongKhai";
    public static final String USER = "lab3_user";
    private static final String HISTORY_PERMISSION_STATE = "LAB01";
    private static Settings settings;
    private static boolean ready;

    private DbConfig() {
    }

    public static synchronized void set(String server, int port, String database,
                                        String user, char[] password) {
        replace(validate(server, port, database, user, password), false);
    }

    public static synchronized void clear() {
        replace(null, false);
    }

    public static synchronized boolean isReady() {
        return ready;
    }

    public static Connection open() throws SQLException {
        Settings snapshot;
        synchronized (DbConfig.class) {
            if (!ready) {
                throw new SQLException("Chưa có kết nối SQL Server cho LAB 3.", "08003");
            }
            snapshot = settings.copy();
        }
        try {
            return connect(snapshot);
        } finally {
            snapshot.erase();
        }
    }

    public static String test() throws SQLException {
        Settings selected;
        Settings snapshot;
        synchronized (DbConfig.class) {
            selected = settings;
            if (selected == null) {
                throw new SQLException("Chưa có thông tin kết nối SQL Server.", "08003");
            }
            snapshot = selected.copy();
        }
        try {
            String description = verify(snapshot);
            synchronized (DbConfig.class) {
                if (settings == selected) {
                    ready = true;
                }
            }
            return description;
        } finally {
            snapshot.erase();
        }
    }

    static String test(String server, int port, String database,
                       String user, char[] password) throws SQLException {
        Settings candidate = validate(server, port, database, user, password);
        try {
            String description = verify(candidate);
            synchronized (DbConfig.class) {
                replace(candidate.copy(), true);
            }
            return description;
        } finally {
            candidate.erase();
        }
    }

    static String connectionError(SQLException error) {
        if (HISTORY_PERMISSION_STATE.equals(error.getSQLState())) {
            return "Thiếu bảng dbo.History hoặc quyền SELECT/INSERT.";
        }
        if (error.getErrorCode() == 18456) {
            return "SQL Server từ chối đăng nhập. Kiểm tra lab3_user và Mixed Mode.";
        }
        if (error.getErrorCode() == 4060) {
            return "Không truy cập được cơ sở dữ liệu LAB 3.";
        }
        if ("08003".equals(error.getSQLState())) {
            return "Hãy mở Kết nối SQL Server và kiểm tra kết nối trước.";
        }
        return "Kiểm tra dịch vụ SQLEXPRESS, cổng TCP và cấu hình LAB 3.";
    }

    private static Settings validate(String server, int port, String database,
                                     String user, char[] password) {
        String host = server.strip().toLowerCase(Locale.ROOT);
        if (!host.equals("localhost") && !host.equals("127.0.0.1")) {
            throw new IllegalArgumentException("Server phải là localhost hoặc 127.0.0.1.");
        }
        if (port < 1 || port > 65535) {
            throw new IllegalArgumentException("Port phải nằm trong khoảng 1–65535.");
        }
        if (!DATABASE.equals(database) || !USER.equals(user)) {
            throw new IllegalArgumentException("Chỉ dùng cơ sở dữ liệu và tài khoản của LAB 3.");
        }
        if (password.length == 0) {
            throw new IllegalArgumentException("Nhập mật khẩu của lab3_user.");
        }
        return new Settings(host, port, password.clone());
    }

    private static void replace(Settings next, boolean verified) {
        if (settings != null) {
            settings.erase();
        }
        settings = next;
        ready = verified;
    }

    private static Connection connect(Settings selected) throws SQLException {
        SQLServerDataSource source = new SQLServerDataSource();
        source.setServerName(selected.server());
        source.setPortNumber(selected.port());
        source.setDatabaseName(DATABASE);
        source.setApplicationName("LAB3_MaHoaKhoaCongKhai");
        source.setEncrypt(true);
        source.setTrustServerCertificate(true);
        source.setLoginTimeout(5);
        source.setSocketTimeout(8000);
        return source.getConnection(USER, new String(selected.password()));
    }

    private static String verify(Settings selected) throws SQLException {
        String permissions = """
                SELECT HAS_PERMS_BY_NAME(N'dbo.History', N'OBJECT', N'SELECT'),
                       HAS_PERMS_BY_NAME(N'dbo.History', N'OBJECT', N'INSERT')
                """;
        try (Connection connection = connect(selected);
                Statement statement = connection.createStatement();
                ResultSet result = statement.executeQuery(permissions)) {
            if (!result.next() || result.getInt(1) != 1 || result.getInt(2) != 1) {
                throw new SQLException("Không có quyền đọc và ghi dbo.History.",
                        HISTORY_PERMISSION_STATE);
            }
            DatabaseMetaData metadata = connection.getMetaData();
            return "Kết nối thành công với " + connection.getCatalog()
                    + " (SQL Server " + metadata.getDatabaseProductVersion() + ").";
        }
    }

    private record Settings(String server, int port, char[] password) {
        Settings copy() {
            return new Settings(server, port, password.clone());
        }

        void erase() {
            Arrays.fill(password, '\0');
        }
    }
}
