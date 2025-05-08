package it.sevenbits.sevenquizzes.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Login failed exception
 */
@ResponseStatus(HttpStatus.UNAUTHORIZED)
public class LoginFailedException extends RuntimeException {
    /**
     * Constructor with a cause
     * @param message error message
     * @param cause cause
     */
    public LoginFailedException(final String message, final Throwable cause) {
        super(message, cause);
    }

    /**
     * Default constructor
     * @param message error message
     */
    public LoginFailedException(final String message) {
        super(message);
    }
}

