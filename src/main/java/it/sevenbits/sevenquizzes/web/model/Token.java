package it.sevenbits.sevenquizzes.web.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Token model
 */
public class Token {
    private final String token;

    /**
     * Default constructor
     * @param token token value
     */
    @JsonCreator
    public Token(@JsonProperty final String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }
}
