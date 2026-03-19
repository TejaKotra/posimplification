package se.telenor.posimplification.exception;

public class EntityNotFoundServerException extends RuntimeException {
    public EntityNotFoundServerException(String message) {
        super(message);
    }
}
