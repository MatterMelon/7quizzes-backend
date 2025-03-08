package it.sevenbits.sevenquizzes.web.model;

/**
 * A model for a response on a game start request
 */
public class GameStartResponse {
    private final String questionId;

    /**
     * Default constructor
     * @param id id of the first question
     */
    public GameStartResponse(final String id) {
        questionId = id;
    }

    public String getQuestionId() {
        return questionId;
    }
}
