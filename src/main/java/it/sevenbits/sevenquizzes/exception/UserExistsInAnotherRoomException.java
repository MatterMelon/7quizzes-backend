package it.sevenbits.sevenquizzes.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Exception for a case when player already exists in another room
 */
@ResponseStatus(code = HttpStatus.CONFLICT, reason = "User with provided id in another room, need to leave first")
public class UserExistsInAnotherRoomException extends RuntimeException {
    /**
     * Exception for a case when player already exists in another room
     * @param message message
     */
    public UserExistsInAnotherRoomException(final String message) {
        super(message);
    }
}
