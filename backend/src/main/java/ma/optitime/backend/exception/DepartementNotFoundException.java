package ma.optitime.backend.exception;

public class DepartementNotFoundException extends RuntimeException {
    public DepartementNotFoundException(Long id) {
        super("Departement not found with id: " + id);
    }
}