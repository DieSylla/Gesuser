package exception;

/**
 * Unchecked wrapper for JDBC SQLExceptions.
 *
 * Why unchecked (RuntimeException)?
 *   DB failures (connection down, query error) are not recoverable at the
 *   service level — they flow straight to the 500 error page via web.xml.
 *   Declaring SQLException on every service/servlet method would just add noise.
 *
 * Usage in UserDao:
 *   } catch (SQLException e) {
 *       throw new DatabaseException("Failed to retrieve users.", e);
 *   }
 */
public class DatabaseException extends RuntimeException {

    public DatabaseException(String message, Throwable cause) {
        super(message, cause);
    }
}
