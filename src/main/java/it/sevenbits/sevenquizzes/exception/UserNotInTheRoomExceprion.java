package it.sevenbits.sevenquizzes.exception;

/**
 * Exception for case when user with provided id not in the room
 */
public class UserNotInTheRoomExceprion extends RuntimeException {
  /**
   * Exception for case when user with provided id not in the room
   * @param message message
   */
    public UserNotInTheRoomExceprion(final String message) {
        super(message);
    }
}
