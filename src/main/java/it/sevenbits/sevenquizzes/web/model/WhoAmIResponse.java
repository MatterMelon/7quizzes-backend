package it.sevenbits.sevenquizzes.web.model;

import java.util.Set;

/**
 * WhoAmI response model
 */
public class WhoAmIResponse {
    private final String playerId;
    private final String name;
    private final Set<String> roles;


    /**
     * Default constructor
     * @param playerId player id
     * @param name name
     * @param roles roles
     */
    public WhoAmIResponse(final String playerId, final String name, final Set<String> roles) {
        this.playerId = playerId;
        this.name = name;
        this.roles = roles;
    }

    public String getPlayerId() {
        return playerId;
    }

    public String getName() {
        return name;
    }

    public Set<String> getRoles() {
        return roles;
    }
}
