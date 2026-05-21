package exception;

/**
 * Thrown when a requested user ID does not exist in the registry.
 * Used by the service layer; caught and translated to a user-friendly
 * message in the servlet layer.
 */
public class UserNotFoundException extends Exception {

    public UserNotFoundException(String message) {
        super(message);
    }
}
