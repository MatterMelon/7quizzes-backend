package it.sevenbits.sevenquizzes.web.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.annotation.Nonnull;

/**
 * Model for a create room requests
 */
public class CreateRoomRequestBody {
    @Nonnull
    private final String playerId;
    @Nonnull
    private final String roomName;

    /**
     * Default constructor
     * @param playerId player id
     * @param roomName room name
     */
    @JsonCreator
    public CreateRoomRequestBody(@JsonProperty final String playerId, @JsonProperty final String roomName) {
        this.playerId = playerId;
        this.roomName = roomName;
    }

    public String getRoomName() {
        return roomName;
    }

    public String getPlayerId() {
        return playerId;
    }
}
