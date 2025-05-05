package it.sevenbits.sevenquizzes.web.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.annotation.Nonnull;

/**
 * Model for a create room requests
 */
public class CreateRoomRequestBody {
    @Nonnull
    private final String roomName;

    /**
     * Default constructor
     * @param roomName room name
     */
    @JsonCreator
    public CreateRoomRequestBody(@JsonProperty final String roomName) {
        this.roomName = roomName;
    }

    public String getRoomName() {
        return roomName;
    }
}
