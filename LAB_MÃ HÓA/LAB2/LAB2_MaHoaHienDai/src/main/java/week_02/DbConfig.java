package week_02;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Properties;

public final class DbConfig {
    public static final String DATABASE = "LAB2_MaHoaHienDai";
    private static Settings settings;
    private static long revision;

    private record Settings(String server, int port, String user, char[] password) {
        Connection open() throws SQLException {
            String url = "jdbc:sqlserver://" + server + ":" + port
                    + ";databaseName=" + DATABASE
                    + ";encrypt=true;trustServerCertificate=true;loginTimeout=4;socketTimeout=6000";
            Properties credentials = new Properties();
            credentials.setProperty("user", user);
            credentials.setProperty("password", new String(password));
            return DriverManager.getConnection(url, credentials);
        }
    }

    private DbConfig() {
    }

    /** Thay cấu hình sau khi đã xác nhận kết nối được. */
    public static synchronized String connect(String server, int port, String database,
            String user, char[] password) throws SQLException {
        if (!server.matches("[A-Za-z0-9.-]+") || port < 1 || port > 65535) {
            throw new IllegalArgumentException("Hãy nhập Server và Port hợp lệ (1–65535).");
        }
        if (!DATABASE.equalsIgnoreCase(database) || user.isBlank() || password.length == 0) {
            throw new IllegalArgumentException("Cần database LAB2_MaHoaHienDai, User và Password SQL.");
        }
        Settings candidate = new Settings(server, port, user, password.clone());
        try (Connection connection = candidate.open()) {
            var metadata = connection.getMetaData();
            String result = metadata.getDatabaseProductName() + " " + metadata.getDatabaseProductVersion()
                    + " | " + connection.getCatalog();
            clear();
            settings = candidate;
            return result;
        } finally {
            if (settings != candidate) {
                Arrays.fill(candidate.password(), '\0');
            }
        }
    }

    public static synchronized void clear() {
        if (settings != null) {
            Arrays.fill(settings.password(), '\0');
            settings = null;
            revision++;
        }
    }

    public static synchronized long revision() {
        return revision;
    }

    public static synchronized boolean isReady() {
        return settings != null;
    }

    public static synchronized Connection open() throws SQLException {
        if (settings == null) {
            throw new SQLException("Chưa kết nối SQL Server. Mở form Kết nối SQL Server trước.");
        }
        return settings.open();
    }
}
