package it.sevenbits.sevenquizzes.core.model;

/**
 * Answer info model
 */
public class AnswerInfo {
    private final boolean isQuestionCorrect;
    private final Question question;
    private final String nextQuestionId;
    private final int playerScore;

    /**
     * Default constructor
     * @param isQuestionCorrect is the question is the actual question for the player
     * @param question answered question
     * @param nextQuestionId id of the next question
     * @param playerScore player score
     */
    public AnswerInfo(final boolean isQuestionCorrect, final Question question, final String nextQuestionId, final int playerScore) {
        this.isQuestionCorrect = isQuestionCorrect;
        this.question = question;
        this.nextQuestionId = nextQuestionId;
        this.playerScore = playerScore;
    }

    public boolean getIsQuestionCorrect() {
        return this.isQuestionCorrect;
    }

    public Question getQuestion() {
        return question;
    }

    public String getNextQuestionId() {
        return nextQuestionId;
    }

    public int getPlayerScore() {
        return this.playerScore;
    }
}
