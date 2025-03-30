package it.sevenbits.sevenquizzes.core.service.game;

import it.sevenbits.sevenquizzes.core.model.Game;

import java.sql.SQLException;

/**
 * Game service
 */
public interface IGameService {
    /**
     * Starts a new game
     * @param roomId room id
     * @param playerId player id
     * @param questionCount question count
     * @return id of the first question
     * @throws SQLException e
     */
    String start(String roomId, String playerId, int questionCount) throws SQLException;

    Game getGameByRoomId(String roomId);
}
