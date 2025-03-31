package it.sevenbits.sevenquizzes.web.model;

import java.util.ArrayList;

/**
 * Model for a Game Info response
 */
public class GameInfoResponse {
    private final String status;
    private final String questionId;
    private final int questionNumber;
    private final int questionsCount;
    private final ArrayList<PlayerScoreInfo> playersScore;

    /**
     * Default constructor
     * @param status game status
     * @param questionId first question id
     * @param questionNumber current question number???
     * @param questionCount question count
     * @param playersScore players score
     */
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
