package it.sevenbits.sevenquizzes.core.service.game;

import it.sevenbits.sevenquizzes.core.model.Game;
import it.sevenbits.sevenquizzes.core.model.GameInfo;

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

    /**
     * Gets a game by its room id
     * @param roomId room id
     * @return game
     */
    Game getGameByRoomId(String roomId);

    /**
     * Gets info about a game in a specific room
     * @param roomId game's room
     * @throws SQLException exception
     * @return GameInfoResponse
     */
    GameInfo getGameInfo(String roomId) throws SQLException;

    /**
     * Gets game rules
     * @return rules text
     */
    String getRules();
}
