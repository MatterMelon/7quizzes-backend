package it.sevenbits.sevenquizzes.core.model;

/**
 * Game model.
 */
public class Game {
    private final String id;
    private int totalScore;

    /**
     * Default constructor
     * @param id game id
     * @param totalScore score
     */
    public Game(final String id, final int totalScore) {
        this.id = id;
        this.totalScore = totalScore;
    }

    public String getId() {
        return id;
    }

    public int getTotalScore() {
        return totalScore;
    }

    /**
     * Adds the score from the answered question
     * @param score points amount
     */
    public void addScore(final int score) {
        this.totalScore += score;
    }
}
