package it.sevenbits.sevenquizzes.core.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Room model
 */
public class Room {
    private  final String id;
    private final String ownerId;
    private final String name;
    private List<Player> players;

    /**
     * Default constructor
     * @param id room id
     * @param ownerId room owner id
     * @param name room name
     * @param players host player id
     */
    public Room(final String id, final String ownerId, final String name, final List<Player> players) {
        this.id = id;
        this.ownerId = ownerId;
        this.name = name;
        this.players = players;
    }

    /**
     * Without player
     * @param id id
     * @param ownerId ownwer id
     * @param name name
     */
    public Room(final String id, final String ownerId, final String name) {
        this.id = id;
        this.ownerId = ownerId;
        this.name = name;
        this.players = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getName() {
        return name;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(final List<Player> players) {
        this.players = players;
    }
}
