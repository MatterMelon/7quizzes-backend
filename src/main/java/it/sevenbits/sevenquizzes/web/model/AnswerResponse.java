package it.sevenbits.sevenquizzes.web.model;

public class AnswerResponse {
    private String correctAnswerId;
    private String nextQuestionId;
    private int totalScore;
    private int questionScore;

    public AnswerResponse(
            String correctAnswerId,
            String nextQuestionId,
            int totalScore,
            int questionScore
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
