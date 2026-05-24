package ma.optitime.backend.exception;

public class InvalidGroupSizeException extends RuntimeException {
    public InvalidGroupSizeException(int subSize, int parentSize) {

        super("Subgroup size (" + subSize + ") cannot exceed parent size (" + parentSize + ")");
    }
}
