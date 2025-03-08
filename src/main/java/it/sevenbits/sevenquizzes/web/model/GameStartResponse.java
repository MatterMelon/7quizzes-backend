package it.sevenbits.sevenquizzes.web.model;

public class GameStartResponse {
    private String questionId;

    public GameStartResponse(String id) {
        questionId = id;
    }

    public String getQuestionId() {
        return questionId;
    }
}
