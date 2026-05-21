package service;

import bean.User;
import dao.AuthDao;
import exception.InvalidCredentialsException;
import exception.InvalidInputException;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

/**
 * Business logic for authentication.
 * Keeps session management out of the servlet layer.
 */
public class AuthService {

    public static final String SESSION_USER = "loggedInUser";

    private final AuthDao authDao = new AuthDao();

    /**
     * Validates credentials, then stores the authenticated User in the session.
     *
     * @throws InvalidInputException       if email or password is blank
     * @throws InvalidCredentialsException if no matching user is found
     */
    public User login(String email, String password, HttpServletRequest request)
            throws InvalidInputException, InvalidCredentialsException {

        if (isBlank(email))
            throw new InvalidInputException("Email is required.");
        if (isBlank(password))
            throw new InvalidInputException("Password is required.");

        String normalizedEmail = email.trim().toLowerCase();

        User user = authDao.findByEmailAndPassword(normalizedEmail, password.trim());
        if (user == null) {
            throw new InvalidCredentialsException("Invalid email or password.");
        }

        // Invalidate old session to prevent session fixation, then create a fresh one
        HttpSession oldSession = request.getSession(false);
        if (oldSession != null)
            oldSession.invalidate();

        HttpSession session = request.getSession(true);
        session.setAttribute(SESSION_USER, user);

        return user;
    }

    /** Destroys the current session. */
    public void logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null)
            session.invalidate();
    }

    // ── PRIVATE ───────────────────────────────────────────────────

    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
