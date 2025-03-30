package it.sevenbits.sevenquizzes.web.model;

public class PlayerScoreInfo {
    private String playerId;
    private int score;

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
