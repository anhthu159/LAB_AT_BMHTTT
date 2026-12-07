package week_02;

import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Arrays;

public final class UserDao {
    private static final int ITERATIONS = 120_000;

    private UserDao() {
    }

    public static void register(String username, char[] password) throws SQLException {
        if (!username.matches("[A-Za-z0-9_.]{3,40}")) {
            throw new IllegalArgumentException("Username cần 3–40 ký tự, chỉ gồm chữ không dấu, số, _ hoặc dấu chấm.");
        }
        if (password.length < 8) {
            throw new IllegalArgumentException("Mật khẩu phải có ít nhất 8 ký tự.");
        }
        byte[] salt = CipherUtil.randomBytes(16);
        byte[] hash = CipherUtil.pbkdf2(password, salt, ITERATIONS, 256);
        String sql = "INSERT INTO dbo.app_users(username, salt, password_hash) VALUES (?, ?, ?)";
        try (Connection connection = DbConfig.open(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setNString(1, username);
            statement.setBytes(2, salt);
            statement.setBytes(3, hash);
            statement.executeUpdate();
        } catch (SQLException ex) {
            if (ex.getErrorCode() == 2601 || ex.getErrorCode() == 2627) {
                throw new IllegalArgumentException("Username đã tồn tại.", ex);
            }
            throw ex;
        } finally {
            Arrays.fill(hash, (byte) 0);
        }
    }

    public static boolean login(String username, char[] password) throws SQLException {
        String sql = "SELECT salt, password_hash FROM dbo.app_users WHERE username = ?";
        try (Connection connection = DbConfig.open(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setNString(1, username);
            try (ResultSet row = statement.executeQuery()) {
                if (!row.next()) {
                    return false;
                }
                byte[] actual = CipherUtil.pbkdf2(password, row.getBytes(1), ITERATIONS, 256);
                try {
                    return MessageDigest.isEqual(row.getBytes(2), actual);
                } finally {
                    Arrays.fill(actual, (byte) 0);
                }
            }
        }
    }

    public static String newTicket() {
        return CipherUtil.hex(CipherUtil.randomBytes(16));
    }
}
