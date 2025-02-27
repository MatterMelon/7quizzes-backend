package it.sevenbits.sevenquizzes.core.service.game;

/**
 * Game service
 */
public interface IGameService {
    /**
     * Starts a new game
     * @return id of the first question
     */
    String start();
}
