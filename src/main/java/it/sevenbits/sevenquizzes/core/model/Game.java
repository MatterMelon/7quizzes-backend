package it.sevenbits.sevenquizzes.core.model;

/**
 * Game model.
 */
public class Game {
    private final String id;
    private final String roomId;
    private int totalScore;
    private final int questionCount = 4;
    private String status;
    private String playerId;

    /**
     * Default constructor
     * @param id game id
     * @param roomId room id
     * @param playerId player id
     * @param totalScore score
     * @param status status of the game
     */
    public Game(final String id, final String roomId, final String playerId, final int totalScore, final String status) {
        this.id = id;
        this.roomId = roomId;
        this.playerId = playerId;
        this.totalScore = totalScore;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public String getRoomId() {
        return roomId;
    }

    public int getTotalScore() {
        return totalScore;
    }

    public int getQuestionCount() {
        return questionCount;
    }

    public String getStatus() {
        return status;
    }

    public String getPlayerId() {
        return playerId;
    }

    /**
     * Adds the score from the answered question
     * @param score points amount
     */
    public void addScore(final int score) {
        this.totalScore += score;
    }
}
