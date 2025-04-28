package it.sevenbits.sevenquizzes.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.UNAUTHORIZED)
public class LoginFailedException extends RuntimeException{
    public LoginFailedException(final String message, final Throwable cause) {
        super(message, cause);
    }

    public LoginFailedException(final String message) {
        super(message);
    }
}

