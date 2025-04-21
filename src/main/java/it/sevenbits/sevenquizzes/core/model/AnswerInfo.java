package it.sevenbits.sevenquizzes.core.model;

/**
 * Answer info model
 */
public class AnswerInfo {
    private final Game game;
    private final Question question;
    private final String nextQuestionId;

    /**
     * Default constructor
     * @param game game
     * @param question answered question
     * @param nextQuestionId id of the next question
     */
    public AnswerInfo(final Game game, final Question question, final String nextQuestionId) {
        this.game = game;
        this.question = question;
        this.nextQuestionId = nextQuestionId;
    }

    public Question getQuestion() {
        return question;
    }

    public String getNextQuestionId() {
        return nextQuestionId;
    }

    public Game getGame() {
        return game;
    }
}
