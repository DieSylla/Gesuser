package exception;

/**
 * Thrown when user-submitted form data fails validation
 * (blank field, bad email format, password too short, etc.).
 */
public class InvalidInputException extends Exception {

    public InvalidInputException(String message) {
        super(message);
    }
}
