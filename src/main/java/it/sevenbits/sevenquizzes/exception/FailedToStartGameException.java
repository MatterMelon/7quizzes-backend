package it.sevenbits.sevenquizzes.exception;

/**
 * Failed to start a game exception
 */
public class FailedToStartGameException extends RuntimeException {
    /**
     * Default constructor
     * @param message error message
     */
    public FailedToStartGameException(final String message) {
        super(message);
    }
}
