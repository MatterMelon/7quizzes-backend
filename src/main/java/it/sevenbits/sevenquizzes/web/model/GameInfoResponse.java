package it.sevenbits.sevenquizzes.web.model;

import java.util.ArrayList;

public class GameInfoResponse {
    private String status;
    private String questionId;
    private int questionNumber;
    private int questionsCount;
    private ArrayList<PlayerScoreInfo> playersScore;

    public GameInfoResponse(
            final String status,
            final String questionId,
            final int questionNumber,
            final int questionCount,
            final ArrayList<PlayerScoreInfo> playersScore
    ) {
        this.status = status;
        this.questionId = questionId;
        this.questionNumber = questionNumber;
        this.questionsCount = questionCount;
        this.playersScore = playersScore;
    }

    public String getStatus() {
        return status;
    }

    public String getQuestionId() {
        return questionId;
    }

    public int getQuestionsCount() {
        return questionsCount;
    }

    public int getQuestionNumber() {
        return questionNumber;
    }

    public ArrayList<PlayerScoreInfo> getPlayersScore() {
        return playersScore;
    }
}
