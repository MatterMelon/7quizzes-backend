package it.sevenbits.sevenquizzes.core.model;

/**
 * Game model.
 */
public class Game {
    private final String id;
    private final String roomId;
    private final int questionCount;
    private String status;

    /**
     * Default constructor
     * @param id game id
     * @param roomId room id
     * @param questionCount  amount of questions for the game
     * @param status status of the game
     */
    public Game(final String id, final String roomId, final int questionCount, final String status) {
        this.id = id;
        this.roomId = roomId;
        this.questionCount = questionCount;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public String getRoomId() {
        return roomId;
    }

    public int getQuestionCount() {
        return questionCount;
    }

    public String getStatus() {
        return status;
    }

}
