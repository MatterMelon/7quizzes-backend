package it.sevenbits.sevenquizzes.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class SignUpFailedException extends RuntimeException {
    public SignUpFailedException(final String message) {
        super(message);
    }
}
