package dao;

import bean.User;
import exception.DatabaseException;
import util.DBConnection;

import java.sql.*;

/**
 * Data-access operations specific to authentication.
 * Reuses the existing `users` table — no schema change required.
 */
public class AuthDao {

    private static final String SQL_FIND_BY_EMAIL_AND_PASSWORD = "SELECT id, name, email, password FROM users WHERE email = ? AND password = ?";

    /**
     * Returns the matching User or null if credentials are wrong.
     */
    public User findByEmailAndPassword(String email, String password) {
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_EMAIL_AND_PASSWORD)) {

            ps.setString(1, email);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new User(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("password"));
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to authenticate user.", e);
        }
        return null;
    }
}
