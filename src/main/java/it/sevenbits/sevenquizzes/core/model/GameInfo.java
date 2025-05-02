package it.sevenbits.sevenquizzes.core.model;

/**
 * Business model for a game info
 */
public class GameInfo {
    private final Game game;
    private final Question question;

    /**
     * Default constructor
     * @param game game
     * @param question question
     */
    public GameInfo(final Game game, final Question question) {
        this.game = game;
        this.question = question;
    }

    public Game getGame() {
        return game;
    }

    public Question getQuestion() {
        return question;
    }
}
