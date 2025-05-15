package it.sevenbits.sevenquizzes.core.model;

/**
 * Player model
 */
public class Player {
    private String playerId;

    /**
     * Default constructor
     * @param playerId player id
     */
    public Player(final String playerId) {
        this.playerId = playerId;
    }

    public String getPlayerId() {
        return playerId;
    }
}
