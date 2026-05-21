package exception;

/**
 * Thrown when email/password combination does not match any user in the
 * registry.
 */
public class InvalidCredentialsException extends Exception {

    public InvalidCredentialsException(String message) {
        super(message);
    }
}
