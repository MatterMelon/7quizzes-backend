package it.sevenbits.sevenquizzes.web.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.*;

public class GetRoomResponse {
    private final String id;
    private final String name;
    private final List<PlayerId> players = new ArrayList<>();

    @JsonCreator
    public GetRoomResponse(
           @JsonProperty final String id,
           @JsonProperty final String name,
           @JsonProperty final String playerId
    ) {
        this.id = id;
        this.name = name;
        this.players.add(new PlayerId(playerId));
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public List<PlayerId> getPlayers() {
        return players;
    }
}
