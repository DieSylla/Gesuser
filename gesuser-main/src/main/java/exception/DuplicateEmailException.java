package exception;

/**
 * Thrown when a user tries to register or update to an email address
 * that already belongs to another user in the registry.
 */
public class DuplicateEmailException extends Exception {

    public DuplicateEmailException(String message) {
        super(message);
    }
}
