package ma.optitime.backend.exception;

public class DepartementNotFoundException extends RuntimeException {
    public DepartementNotFoundException(String message) {

        super(message);
    }
    public DepartementNotFoundException(Long id){
        super("Departement not found with ID " + id);
    }
}