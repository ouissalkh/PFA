package ma.optitime.backend.exception;

public class DuplicateMajorException extends RuntimeException {
    public DuplicateMajorException(String field, String value) {

        super("Major " + field + " '" + value + "' already exists");
    }
}
