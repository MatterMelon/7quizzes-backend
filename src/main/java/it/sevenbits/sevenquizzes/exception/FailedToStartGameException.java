package it.sevenbits.sevenquizzes.exception;

public class FailedToStartGameException extends RuntimeException {
    public FailedToStartGameException(String message) {
        super(message);
    }
}
