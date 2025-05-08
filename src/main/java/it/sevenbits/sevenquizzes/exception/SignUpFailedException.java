package it.sevenbits.sevenquizzes.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Sign up failed excetion
 */
@ResponseStatus(HttpStatus.BAD_REQUEST)
public class SignUpFailedException extends RuntimeException {
    /**
     * Default constructor
     * @param message error message
     */
    public SignUpFailedException(final String message) {
        super(message);
    }
}
