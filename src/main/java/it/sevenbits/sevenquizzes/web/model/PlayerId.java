package it.sevenbits.sevenquizzes.web.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.annotation.Nonnull;

/**
 * A model for a player id
 */
public class PlayerId {
    @Nonnull
    private final String playerId;

    /**
     * Default constructor
     * @param playerId player id
     */
    @JsonCreator
    public PlayerId(@JsonProperty final String playerId) {
        this.playerId = playerId;
    }

    public String getPlayerId() {
        return playerId;
    }
}
