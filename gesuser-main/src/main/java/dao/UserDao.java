package dao;

import bean.User;
import exception.DatabaseException;
import exception.DuplicateEmailException;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * JDBC-backed repository for User entities.
 *
 * Rules enforced here:
 *   - PreparedStatements only (no string concatenation → no SQL injection)
 *   - Every Connection is opened and closed inside the same method (try-with-resources)
 *   - SQL errors are wrapped in DatabaseException (unchecked) or DuplicateEmailException (checked)
 *   - No business logic — that belongs in UserService
 */
public class UserDao {

    // ── SQL CONSTANTS ──────────────────────────────────────────────
    private static final String SQL_FIND_ALL =
        "SELECT id, name, email, password FROM users ORDER BY id";

    private static final String SQL_FIND_BY_ID =
        "SELECT id, name, email, password FROM users WHERE id = ?";

    private static final String SQL_FIND_BY_EMAIL =
        "SELECT id, name, email, password FROM users WHERE email = ?";

    private static final String SQL_EXISTS_BY_EMAIL =
        "SELECT 1 FROM users WHERE email = ?";

    private static final String SQL_INSERT =
        "INSERT INTO users (name, email, password) VALUES (?, ?, ?)";

    private static final String SQL_UPDATE =
        "UPDATE users SET name = ?, email = ?, password = ? WHERE id = ?";

    private static final String SQL_DELETE =
        "DELETE FROM users WHERE id = ?";

    // ── FIND ALL ───────────────────────────────────────────────────
    public List<User> findAll() {
        List<User> users = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_FIND_ALL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                users.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to retrieve user list.", e);
        }
        return users;
    }

    // ── FIND BY ID ─────────────────────────────────────────────────
    public User findById(int id) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_ID)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to retrieve user #" + id + ".", e);
        }
        return null;
    }

    // ── EXISTS BY EMAIL ────────────────────────────────────────────
    public boolean existsByEmail(String email) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_EXISTS_BY_EMAIL)) {

            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to check email uniqueness.", e);
        }
    }

    // ── FIND BY EMAIL ──────────────────────────────────────────────
    public User findByEmail(String email) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_EMAIL)) {

            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to find user by email.", e);
        }
        return null;
    }

    // ── SAVE (INSERT) ──────────────────────────────────────────────
    /**
     * Inserts a new user. Sets the generated ID back on the User object.
     *
     * @throws DuplicateEmailException if the email already exists in the DB
     *         (caught from the UNIQUE constraint violation).
     */
    public void save(User user) throws DuplicateEmailException {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_INSERT,
                                        Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.executeUpdate();

            // Write the auto-generated PK back to the User object
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    user.setId(keys.getInt(1));
                }
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new DuplicateEmailException(
                "The email \"" + user.getEmail() + "\" is already registered.");
        } catch (SQLException e) {
            throw new DatabaseException("Failed to save user.", e);
        }
    }

    // ── UPDATE ─────────────────────────────────────────────────────
    /**
     * @throws DuplicateEmailException if the new email belongs to a different user.
     */
    public void update(User user) throws DuplicateEmailException {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setInt(4, user.getId());
            ps.executeUpdate();

        } catch (SQLIntegrityConstraintViolationException e) {
            throw new DuplicateEmailException(
                "The email \"" + user.getEmail() + "\" is already used by another user.");
        } catch (SQLException e) {
            throw new DatabaseException("Failed to update user #" + user.getId() + ".", e);
        }
    }

    // ── DELETE ──────────────────────────────────────────────────────
    public void delete(int id) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_DELETE)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DatabaseException("Failed to delete user #" + id + ".", e);
        }
    }

    // ── ROW MAPPER (private helper) ────────────────────────────────
    private User mapRow(ResultSet rs) throws SQLException {
        return new User(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getString("email"),
            rs.getString("password")
        );
    }
}
