package it.sevenbits.sevenquizzes.core.model;

public class Room {
    private  final String id;
    private final String name;

    public Room(final String id, final String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
