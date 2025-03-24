package it.sevenbits.sevenquizzes.web.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CreateRoomRequestBody {
    private final String playerId;
    private final String roomName;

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
