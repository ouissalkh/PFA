package ma.optitime.backend.exception;

public class MajorNotFoundException extends RuntimeException {
    public MajorNotFoundException(String message) {
        super(message);
    }

    public MajorNotFoundException(Long id) {
        super("Major not found with ID " + id);
    }
}