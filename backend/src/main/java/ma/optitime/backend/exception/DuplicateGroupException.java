package ma.optitime.backend.exception;

public class DuplicateGroupException extends RuntimeException {
    public DuplicateGroupException(String field, String value) {
        super("Group " + field + " '" + value + "' already exists");
    }
}