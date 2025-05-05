package it.sevenbits.sevenquizzes.web.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import it.sevenbits.sevenquizzes.core.model.Player;

import java.util.ArrayList;
import java.util.List;

/**
 * A model for a response to a "get room" request
 */
public class GetRoomResponse {
    private final String roomId;
    private final String ownerId;
    private final String roomName;
    private final List<Player> players;

    /**
     * Default constructor
     * @param id room id
     * @param ownerId room owner id
     * @param name room name
     * @param players players list
     */
    public GetRoomResponse(
           final String id,
           final String ownerId,
           final String name,
           final List<Player> players
    ) {
        this.roomId = id;
        this.ownerId = ownerId;
        this.roomName = name;
        this.players = players;
    }

    public String getRoomName() {
        return roomName;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getRoomId() {
        return roomId;
    }

    public List<Player> getPlayers() {
        return players;
    }
}
