package it.sevenbits.sevenquizzes.web.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class GetRoomsResponse {
    private final String roomId;
    private final String roomName;

    @JsonCreator
    public GetRoomsResponse(
            @JsonProperty final String roomId,
            @JsonProperty final String roomName
    ) {
        this.roomId = roomId;
        this.roomName = roomName;
    }

    public String getRoomId() {
        return roomId;
    }

    public String getRoomName() {
        return roomName;
    }
}
