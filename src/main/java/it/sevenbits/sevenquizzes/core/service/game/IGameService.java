package it.sevenbits.sevenquizzes.core.service.game;

import java.sql.SQLException;

/**
 * Game service
 */
public interface IGameService {
    /**
     * Starts a new game
     * @return id of the first question
     * @throws SQLException e
     */
    String start() throws SQLException;
}
