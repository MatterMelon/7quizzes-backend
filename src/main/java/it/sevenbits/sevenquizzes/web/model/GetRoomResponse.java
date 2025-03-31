package it.sevenbits.sevenquizzes.web.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

/**
 * A model for a response to a "get room" request
 */
public class GetRoomResponse {
    private final String roomId;
    private final String roomName;
    private final List<PlayerId> players = new ArrayList<>();

    /**
     * Default constructor
     * @param id room id
     * @param name room name
     * @param playerId player host id
     */
    @JsonCreator
    public GetRoomResponse(
           @JsonProperty final String id,
           @JsonProperty final String name,
           @JsonProperty final String playerId
    ) {
        this.roomId = id;
        this.roomName = name;
        this.players.add(new PlayerId(playerId));
    }

    public String getRoomName() {
        return roomName;
    }

    public String getRoomId() {
        return roomId;
    }

    public List<PlayerId> getPlayers() {
        return players;
    }
}
