package it.sevenbits.sevenquizzes.core.model;

/**
 * Static class for containing game statuses
 */
public final class GameStatus {
    /**
     * Game is ready status
     */
    public static final String READY_TO_START = "READY_TO_START";

    /**
     * Game in progress status
     */
    public static final String IN_PROGRESS = "IN_PROGRESS";

    /**
     * Game is finished status
     */
    public static final String FINISHED = "FINISHED";

    private GameStatus() {};
}
