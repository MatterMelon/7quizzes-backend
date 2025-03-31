package it.sevenbits.sevenquizzes.web.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Model for a "create room" response
 */
public class CreateRoomResponse {
    private final String roomId;
    private final String roomName;
    private final List<String> players = new ArrayList<>();

    /**
     * Default constructor
     * @param id room id
     * @param name room name
     * @param playerId player id
     */
    public CreateRoomResponse(final String id, final String name, final String playerId) {
        this.roomId = id;
        this.roomName = name;
        this.players.add(playerId);
    }

    public String getRoomId() {
        return roomId;
    }

    public String getRoomName() {
        return roomName;
    }

    public List<String> getPlayers() {
        return players;
    }
}
