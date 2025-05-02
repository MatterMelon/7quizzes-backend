package it.sevenbits.sevenquizzes.exception;

/**
 * Room not found exception
 */
public class RoomNotFoundException extends RuntimeException {
    /**
     * room not found exception
     * @param message message
     */
    public RoomNotFoundException(final String message) {
        super(message);
    }
}
