package it.sevenbits.sevenquizzes.web.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Token model
 */
public class Token {
    private final String accessToken;

    /**
     * Default constructor
     * @param token token value
     */
    @JsonCreator
    public Token(@JsonProperty final String token) {
        this.accessToken = token;
    }

    public String getAccessToken() {
        return accessToken;
    }
}
