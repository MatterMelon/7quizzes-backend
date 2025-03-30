package it.sevenbits.sevenquizzes.exception;

public class GameIsAlreadyRunningException extends RuntimeException {
    public GameIsAlreadyRunningException(String message) {
        super(message);
    }
}
