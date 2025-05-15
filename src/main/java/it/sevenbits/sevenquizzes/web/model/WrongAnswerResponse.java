package it.sevenbits.sevenquizzes.web.model;

/**
 * Model for an answer on a wrong question
 */
public class WrongAnswerResponse {
    private final String questionId;
    private final int totalScore;

    /**
     * Constructor
     * @param questionId question id
     * @param totalScore score
     */
    public WrongAnswerResponse(final String questionId, final int totalScore) {
        this.questionId = questionId;
        this.totalScore = totalScore;
    }

    public String getQuestionId() {
        return questionId;
    }

    public int getTotalScore() {
        return totalScore;
    }
}
