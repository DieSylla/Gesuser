package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * JDBC connection factory.
 *
 * Each call to getConnection() opens a fresh connection.
 * Callers are responsible for closing it (use try-with-resources in UserDao).
 *
 * Configuration — change these three constants to match your environment:
 *   DB_URL  : jdbc:mysql://localhost:3306/<database_name>?...
 *   DB_USER : the MySQL/MariaDB user you created
 *   DB_PASS : its password
 */
public final class DBConnection {

    // ── CONFIGURATION ─────────────────────────────────────────────
    private static final String DB_URL =
        "jdbc:mysql://localhost:3306/gesuser"
        + "?useSSL=false"
        + "&serverTimezone=UTC"
        + "&allowPublicKeyRetrieval=true"
        + "&characterEncoding=utf8";

    private static final String DB_USER = "gesuser_user";
    private static final String DB_PASS = "gesuser2025";

    // ── DRIVER LOAD ───────────────────────────────────────────────
    static {
        try {
            // MySQL Connector/J 9.x registers itself automatically via SPI,
            // but explicit loading keeps things clear and compatible.
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError(
                "MySQL JDBC driver not found on the classpath.\n"
                + "Make sure mysql-connector-j-9.2.0.jar is in WEB-INF/lib/\n"
                + "Cause: " + e.getMessage()
            );
        }
    }

    private DBConnection() {} // utility class — no instances

    /**
     * Returns a new JDBC Connection.
     * Always call this inside a try-with-resources block:
     *
     *   try (Connection conn = DBConnection.getConnection()) {
     *       ...
     *   }
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
    }
}
