package it.sevenbits.sevenquizzes.web.model;

/**
 * A model for a player score
 */
public class PlayerScoreInfo {
    private final String playerId;
    private final int score;

    /**
     * Default constructor
     * @param playerId player id
     * @param score score
     */
    public PlayerScoreInfo(final String playerId, final int score) {
        this.playerId = playerId;
        this.score = score;
    }

    public String getPlayerId() {
        return playerId;
    }

    public int getScore() {
        return score;
    }
}
