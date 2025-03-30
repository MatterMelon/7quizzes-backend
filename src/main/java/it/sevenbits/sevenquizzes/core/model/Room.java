package it.sevenbits.sevenquizzes.core.model;

public class Room {
    private  final String id;
    private final String name;
    private final String playerId;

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
