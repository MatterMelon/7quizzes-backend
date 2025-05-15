package it.sevenbits.sevenquizzes.core.model;

import java.time.OffsetDateTime;

/**
 * Game model.
 */
public class Game {
    private final String id;
    private final String roomId;
    private final int questionCount;
    private String status;
    private final OffsetDateTime startDateTime;
    private final int timeLimit;

    /**
     * Default constructor
     * @param id game id
     * @param roomId room id
     * @param questionCount  amount of questions for the game
     * @param status status of the game
     * @param startDateTime game start time
     * @param timeLimit time limit for the game
     */
    public Game(
            final String id,
            final String roomId,
            final int questionCount,
            final String status,
            final OffsetDateTime startDateTime,
            final int timeLimit
    ) {
        this.id = id;
        this.roomId = roomId;
        this.questionCount = questionCount;
        this.status = status;
        this.startDateTime = startDateTime;
        this.timeLimit = timeLimit;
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

    public OffsetDateTime getStartDateTime() {
        return startDateTime;
    }

    public int getTimeLimit() {
        return timeLimit;
    }
}
