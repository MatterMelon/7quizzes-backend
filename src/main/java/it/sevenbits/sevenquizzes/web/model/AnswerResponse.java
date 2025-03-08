package it.sevenbits.sevenquizzes.web.model;

/**
 * Model for a response on a question answer request
 */
public class AnswerResponse {
    private String correctAnswerId;
    private String nextQuestionId;
    private int totalScore;
    private int questionScore;

    /**
     * Default constructor
     * @param correctAnswerId correct answer id
     * @param nextQuestionId id of the next question
     * @param totalScore total score
     * @param questionScore score amount for the answered question
     */
    public AnswerResponse(
            final String correctAnswerId,
            final String nextQuestionId,
            final int totalScore,
            final int questionScore
    ) {
        this.correctAnswerId = correctAnswerId;
        this.nextQuestionId = nextQuestionId;
        this.totalScore = totalScore;
        this.questionScore = questionScore;
    }

    public String getCorrectAnswerId() {
        return correctAnswerId;
    }

    public String getNextQuestionId() {
        return nextQuestionId;
    }

    public int getTotalScore() {
        return totalScore;
    }

    public int getQuestionScore() {
        return questionScore;
    }
}
