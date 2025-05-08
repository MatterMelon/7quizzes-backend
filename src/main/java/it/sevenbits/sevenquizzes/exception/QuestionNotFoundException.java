package it.sevenbits.sevenquizzes.exception;

/**
 * Question not found exception
 */
public class QuestionNotFoundException extends RuntimeException {
    /**
     * Question not found exception
     * @param message message
     */
    public QuestionNotFoundException(final String message) {
        super(message);
    }
}
