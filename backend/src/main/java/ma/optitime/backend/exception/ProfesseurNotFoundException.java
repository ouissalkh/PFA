package ma.optitime.backend.exception;

public class ProfesseurNotFoundException extends RuntimeException {
    public ProfesseurNotFoundException(String message) {
        super(message);
    }
}
