package service;

import bean.User;
import dao.UserDao;
import exception.DuplicateEmailException;
import exception.InvalidInputException;
import exception.UserNotFoundException;

import java.util.List;

/**
 * Service layer — all business logic lives here.
 *
 * What changed vs the in-memory version:
 *   - UserDao is now an instance field (not static calls)
 *   - DAO method names updated: getList→findAll, getById→findById,
 *     getByEmail→findByEmail, add→save
 *   - Everything else (validation, exception handling, method signatures)
 *     is identical — the servlets required zero changes.
 */
public class UserService {

    private final UserDao userDao = new UserDao();

    // ── READ ─────────────────────────────────────────────────────

    public List<User> getAllUsers() {
        return userDao.findAll();
    }

    public User getUserById(int id) throws UserNotFoundException {
        User user = userDao.findById(id);
        if (user == null) {
            throw new UserNotFoundException("User #" + id + " was not found.");
        }
        return user;
    }

    // ── CREATE ────────────────────────────────────────────────────

    public void addUser(String name, String email, String password)
            throws InvalidInputException, DuplicateEmailException {

        validate(name, email, password);

        String normalizedEmail = email.trim().toLowerCase();

        // Pre-check gives a nicer error before hitting the DB constraint
        if (userDao.existsByEmail(normalizedEmail)) {
            throw new DuplicateEmailException(
                "The email \"" + email.trim() + "\" is already registered.");
        }

        User user = new User();
        user.setName(name.trim());
        user.setEmail(normalizedEmail);
        user.setPassword(password.trim());
        userDao.save(user); // also throws DuplicateEmailException on race condition
    }

    // ── UPDATE ────────────────────────────────────────────────────

    public void updateUser(int id, String name, String email, String password)
            throws InvalidInputException, UserNotFoundException, DuplicateEmailException {

        validate(name, email, password);
        getUserById(id); // throws UserNotFoundException if absent

        String normalizedEmail = email.trim().toLowerCase();
        User emailOwner = userDao.findByEmail(normalizedEmail);
        if (emailOwner != null && emailOwner.getId() != id) {
            throw new DuplicateEmailException(
                "The email \"" + email.trim() + "\" is already used by another user.");
        }

        userDao.update(new User(id, name.trim(), normalizedEmail, password.trim()));
    }

    // ── DELETE ────────────────────────────────────────────────────

    public void deleteUser(int id) throws UserNotFoundException {
        getUserById(id); // throws if not found
        userDao.delete(id);
    }

    // ── PRIVATE VALIDATION ────────────────────────────────────────

    private void validate(String name, String email, String password)
            throws InvalidInputException {

        if (isBlank(name))
            throw new InvalidInputException("Name is required.");
        if (name.trim().length() < 2)
            throw new InvalidInputException("Name must be at least 2 characters.");

        if (isBlank(email))
            throw new InvalidInputException("Email address is required.");
        if (!email.trim().matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+"))
            throw new InvalidInputException("Please enter a valid email address.");

        if (isBlank(password))
            throw new InvalidInputException("Password is required.");
        if (password.trim().length() < 4)
            throw new InvalidInputException("Password must be at least 4 characters.");
    }

    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
