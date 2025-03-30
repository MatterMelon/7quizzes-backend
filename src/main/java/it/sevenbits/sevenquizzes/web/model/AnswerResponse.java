package it.sevenbits.sevenquizzes.web.model;

/**
 * Model for a response on a question answer request
 */
public class AnswerResponse {
    private String correctAnswerId;
    private String questionId;
    private int totalScore;
    private int questionScore;

    /**
     * Default constructor
     * @param correctAnswerId correct answer id
     * @param questionId id of the next question
     * @param totalScore total score
     * @param questionScore score amount for the answered question
     */
    public AnswerResponse(
            final String correctAnswerId,
            final String questionId,
            final int totalScore,
            final int questionScore
    ) {
        this.correctAnswerId = correctAnswerId;
        this.questionId = questionId;
        this.totalScore = totalScore;
        this.questionScore = questionScore;
    }

    public String getCorrectAnswerId() {
        return correctAnswerId;
    }

    public String getQuestionId() {
        return questionId;
    }

    public int getTotalScore() {
        return totalScore;
    }

    public int getQuestionScore() {
        return questionScore;
    }
}
