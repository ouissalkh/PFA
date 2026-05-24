package ma.optitime.backend.exception;

public class DuplicateDepartementException extends RuntimeException {


    public DuplicateDepartementException(String field, String value) {
        super("Departement " + field + " '" + value + "' already exists");
    }
}