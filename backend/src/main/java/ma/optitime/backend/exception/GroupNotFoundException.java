<<<<<<< HEAD
package ma.optitime.backend.exception;

public class GroupNotFoundException extends RuntimeException {
    public GroupNotFoundException(String message) {
        super(message);
    }
}
||||||| 289702f
=======
package ma.optitime.backend.exception;

/**
 * Custom exception thrown when a Group entity is not found in the database.
 */
public class GroupNotFoundException extends RuntimeException {
    public GroupNotFoundException(String message) {
        super(message);
    }
}
>>>>>>> feature/group
