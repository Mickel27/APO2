package customExceptions;

public class InvalidTrophiesException extends RuntimeException {
    public InvalidTrophiesException() {
        super("Solo se puede tener entre 0 y 9000 copas");
    }
}
