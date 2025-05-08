package it.sevenbits.sevenquizzes.exception;

/**
 * Exception for a case if the game is already running
 */
public class GameIsAlreadyRunningException extends RuntimeException {
    /**
     * Exception for a case if the game is already running
     * @param message message
     */
    public GameIsAlreadyRunningException(final String message) {
        super(message);
    }
}
