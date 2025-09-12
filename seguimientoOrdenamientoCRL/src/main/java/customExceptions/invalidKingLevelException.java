package customExceptions;

public class invalidKingLevelException extends RuntimeException {
    public invalidKingLevelException() {
        super("El rey solo puede tener un nivel entre 0 y 15");
    }
}
