package it.sevenbits.sevenquizzes.core.model;

/**
 * Room model
 */
public class Room {
    private  final String id;
    private final String name;
    private final String playerId;

    /**
     * Default constructor
     * @param id room id
     * @param name room name
     * @param playerId host player id
     */
    public Room(final String id, final String name, final String playerId) {
        this.id = id;
        this.name = name;
        this.playerId = playerId;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPlayerId() {
        return playerId;
    }
}
