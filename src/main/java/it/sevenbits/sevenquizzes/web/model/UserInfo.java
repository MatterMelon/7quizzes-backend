package it.sevenbits.sevenquizzes.web.model;

import java.util.List;

/**
 * User info model
 */
public class UserInfo {
    private final String playerId;
    private final String name;
    private final List<String> roles;

    /**
     * Default constructor
     * @param playerId user id
     * @param name user name
     * @param roles user roles
     */
    public UserInfo(final String playerId, final String name, final List<String> roles) {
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

    public List<String> getRoles() {
        return roles;
    }
}
