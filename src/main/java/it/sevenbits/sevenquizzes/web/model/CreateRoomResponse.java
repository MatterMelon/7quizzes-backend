package it.sevenbits.sevenquizzes.web.model;

import it.sevenbits.sevenquizzes.core.model.Player;

import java.util.List;

/**
 * Model for a "create room" response
 */
public class CreateRoomResponse {
    private final String roomId;
    private final String ownerId;
    private final String roomName;
    private final List<Player> players;

    /**
     * Default constructor
     * @param id room id
     * @param ownerId room owner id
     * @param name room name
     * @param players room players
     */
    public CreateRoomResponse(final String id, final String ownerId, final String name, final List<Player> players) {
        this.roomId = id;
        this.ownerId = ownerId;
        this.roomName = name;
        this.players = players;
    }

    public String getRoomId() {
        return roomId;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getRoomName() {
        return roomName;
    }

    public List<Player> getPlayers() {
        return players;
    }
}
