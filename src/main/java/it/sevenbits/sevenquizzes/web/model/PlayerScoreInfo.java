package it.sevenbits.sevenquizzes.web.model;

/**
 * A model for a player score
 */
public class PlayerScoreInfo {
    private final String playerID;
    private final String name;
    private final int score;

    /**
     * Default constructor
     * @param playerId player id
     * @param name player name
     * @param score score
     */
    public PlayerScoreInfo(final String playerId, final String name, final int score) {
        this.playerID = playerId;
        this.name = name;
        this.score = score;
    }

    public String getPlayerID() {
        return playerID;
    }

    public String getName() {
        return this.name;
    }

    public int getScore() {
        return score;
    }
}
